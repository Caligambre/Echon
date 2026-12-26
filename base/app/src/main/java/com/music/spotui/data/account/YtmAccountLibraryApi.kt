package com.music.spotui.data.account

import app.myspoti.api.Library
import app.myspoti.api.LibraryFilter
import app.myspoti.api.LibraryItem
import app.myspoti.api.LibrarySort
import app.myspoti.api.MediaKind
import app.myspoti.api.MyspotiApi
import app.myspoti.api.Page
import app.myspoti.api.Playlist
import app.myspoti.api.PlaylistSort
import app.myspoti.api.Playlists
import app.myspoti.api.SavedTrack
import app.myspoti.api.Track
import app.myspoti.api.account.AccountLibrary
import app.myspoti.api.sortedFor

/**
 * The account's own library on a provider other than Spotify (YouTube Music), read only, over the
 * app's platform ([base]): [AccountLibrary] is mapped to [Library] and [Playlists] (liked songs,
 * the playlists in the library, their songs) while [account] gives one; everything else, writes
 * included, stays on [base].
 */
internal class YtmAccountLibraryApi(
    private val base: MyspotiApi,
    private val account: () -> AccountLibrary?,
) : MyspotiApi by base {
    private fun active(): AccountLibrary? = account()

    override val library: Library = object : Library by base.library {
        override suspend fun items(
            filter: LibraryFilter,
            sort: LibrarySort,
            folderUri: String?,
            offset: Int,
            limit: Int,
        ): Page<LibraryItem> {
            val src = active() ?: return base.library.items(filter, sort, folderUri, offset, limit)
            // A provider account has no folders, artists or albums in this list: only its playlists.
            if (folderUri != null || (filter != LibraryFilter.ALL && filter != LibraryFilter.PLAYLISTS)) {
                return Page(emptyList(), offset, 0, null)
            }
            val all = src.playlists()
            val items = all.drop(offset).take(limit).map { p ->
                LibraryItem(
                    uri = p.uri,
                    kind = MediaKind.PLAYLIST,
                    name = p.name,
                    subtitle = p.owner,
                    images = p.images,
                    pinned = false,
                    addedAt = null,
                    count = p.trackCount,
                    ownerUri = p.ownerUri,
                )
            }
            val next = (offset + items.size).takeIf { items.isNotEmpty() && it < all.size }
            return Page(items, offset, all.size, next)
        }

        override suspend fun likedTracks(offset: Int, limit: Int): Page<SavedTrack> {
            val src = active() ?: return base.library.likedTracks(offset, limit)
            val p = src.likedTracks(offset, limit)
            return Page(p.items.map { SavedTrack(it, it.addedAt) }, p.offset, p.total, p.nextOffset)
        }

        override suspend fun contains(uris: List<String>): List<Boolean> {
            val src = active() ?: return base.library.contains(uris)
            if (uris.none { it.startsWith(YTM_PLAYLIST_PREFIX) }) return base.library.contains(uris)
            val playlists = runCatching { src.playlists() }.getOrNull()
            val other = uris.filterNot { it.startsWith(YTM_PLAYLIST_PREFIX) }
            val otherSaved = if (other.isEmpty()) emptyList() else base.library.contains(other)
            var at = 0
            return uris.map { u ->
                if (u.startsWith(YTM_PLAYLIST_PREFIX)) playlists?.any { it.uri == u } == true
                else otherSaved[at++]
            }
        }
    }

    override val playlists: Playlists = object : Playlists by base.playlists {
        override suspend fun playlist(uri: String): Playlist {
            val src = active() ?: return base.playlists.playlist(uri)
            return src.playlists().firstOrNull { it.uri == uri }
                ?: throw NoSuchElementException("no playlist $uri")
        }

        override suspend fun tracks(uri: String, offset: Int, limit: Int): Page<Track> {
            val src = active() ?: return base.playlists.tracks(uri, offset, limit)
            return src.playlistTracks(uri, offset, limit)
        }

        override suspend fun sortedTracks(uri: String, sort: PlaylistSort, descending: Boolean): List<Track> {
            val src = active() ?: return base.playlists.sortedTracks(uri, sort, descending)
            val all = ArrayList<Track>()
            var offset = 0
            while (true) {
                val p = src.playlistTracks(uri, offset, PAGE)
                all += p.items
                val next = p.nextOffset ?: break
                if (p.items.isEmpty() || next <= offset) break
                offset = next
            }
            return all.sortedFor(sort, descending)
        }

        override suspend fun mine(): List<Playlist> = active()?.playlists() ?: base.playlists.mine()

        override suspend fun editable(): List<Playlist> {
            if (active() == null) return base.playlists.editable()
            return emptyList()
        }
    }

    private companion object {
        const val YTM_PLAYLIST_PREFIX = "ytmusic:playlist:"
        const val PAGE = 100
    }
}
