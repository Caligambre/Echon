package com.music.spotui.data.account

import app.myspoti.api.ArtistRef
import app.myspoti.api.Image
import app.myspoti.api.Library
import app.myspoti.api.LibraryFilter
import app.myspoti.api.LibrarySort
import app.myspoti.api.MediaKind
import app.myspoti.api.MyspotiApi
import app.myspoti.api.NeutralApi
import app.myspoti.api.NotAvailable
import app.myspoti.api.Page
import app.myspoti.api.Playlist
import app.myspoti.api.PlaylistSort
import app.myspoti.api.Playlists
import app.myspoti.api.SavedTrack
import app.myspoti.api.Track
import app.myspoti.api.account.AccountLibrary
import com.music.spotui.ui.navigation.pageIdOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class YtmAccountLibraryApiTest {
    private class TestBase : MyspotiApi by NeutralApi() {
        private val platform = NeutralApi()
        val sentinel = Playlist(uri = "ytmusic:playlist:sentinel", name = "sentinel", description = null, owner = "Owner sentinel", images = listOf(Image("https://img/sentinel")), trackCount = 0, ownerUri = "ytmusic:user:owner-sentinel")
        val containsCalls = ArrayList<List<String>>()

        override val library: Library = object : Library by platform.library {
            override suspend fun contains(uris: List<String>): List<Boolean> {
                containsCalls += uris
                return uris.map { it == "spotify:track:known" }
            }
        }

        override val playlists: Playlists = object : Playlists by platform.playlists {
            override suspend fun mine(): List<Playlist> = listOf(sentinel)
            override suspend fun editable(): List<Playlist> = listOf(sentinel)
        }
    }

    private class FakeAccountLibrary(
        var liked: List<Track> = emptyList(),
        var playlists: List<Playlist> = emptyList(),
        var tracksByPlaylist: Map<String, List<Track>> = emptyMap(),
    ) : AccountLibrary {
        override val provider: String = "ytmusic"
        var playlistReads = 0
        var failPlaylists: Exception? = null
        val offsets = ArrayList<Int>()

        override suspend fun likedTracks(offset: Int, limit: Int): Page<Track> {
            val items = liked.drop(offset).take(limit)
            return Page(items, offset, liked.size, (offset + items.size).takeIf { items.isNotEmpty() && it < liked.size })
        }

        override suspend fun playlists(): List<Playlist> {
            playlistReads++
            failPlaylists?.let { throw it }
            return playlists
        }

        override suspend fun playlistTracks(uri: String, offset: Int, limit: Int): Page<Track> {
            val all = tracksByPlaylist[uri].orEmpty()
            offsets += offset
            val items = all.drop(offset).take(limit)
            return Page(items, offset, all.size, (offset + items.size).takeIf { items.isNotEmpty() && it < all.size })
        }

        override suspend fun history(limit: Int): List<Track> = emptyList()
    }

    private fun track(id: String, name: String = id, addedAt: String? = null) = Track(
        uri = "ytmusic:track:$id",
        name = name,
        durationMs = 60_000L,
        artists = listOf(ArtistRef("ytmusic:artist:a", "Artist")),
        album = null,
        addedAt = addedAt,
    )

    private fun playlist(id: String, name: String = "Playlist $id", count: Int = 0) = Playlist(
        uri = "ytmusic:playlist:$id",
        name = name,
        description = null,
        owner = "Owner $id",
        images = listOf(Image("https://img/$id")),
        trackCount = count,
        ownerUri = "ytmusic:user:owner-$id",
    )

    @Test fun `without an account the base answers and writes stay unavailable`() = runTest {
        val base = TestBase()
        val api = YtmAccountLibraryApi(base) { null }

        assertTrue(api.library.items().items.isEmpty())
        assertTrue(api.library.likedTracks().items.isEmpty())
        assertEquals(listOf(base.sentinel), api.playlists.mine())
        assertEquals(listOf(base.sentinel), api.playlists.editable())
        assertEquals(
            listOf(false, true, false),
            api.library.contains(listOf("ytmusic:playlist:p1", "spotify:track:known", "ytmusic:playlist:p2")),
        )
        assertEquals(1, base.containsCalls.size)
        assertTrue(runCatching { api.playlists.playlist("ytmusic:playlist:p1") }.exceptionOrNull() is NotAvailable)
        assertTrue(runCatching { api.library.add(listOf("ytmusic:playlist:p1")) }.exceptionOrNull() is NotAvailable)
    }

    @Test fun `liked tracks keep their added date and pagination`() = runTest {
        val tracks = listOf(
            track("a", addedAt = "2026-01-04T10:00:00Z"),
            track("b", addedAt = "2026-01-03T10:00:00Z"),
            track("c", addedAt = null),
            track("d", addedAt = "2026-01-01T10:00:00Z"),
        )
        val api = YtmAccountLibraryApi(TestBase()) { FakeAccountLibrary(liked = tracks) }

        val page = api.library.likedTracks(offset = 1, limit = 2)

        assertEquals(listOf(tracks[1], tracks[2]), page.items.map(SavedTrack::track))
        assertEquals(listOf("2026-01-03T10:00:00Z", null), page.items.map(SavedTrack::addedAt))
        assertEquals(1, page.offset)
        assertEquals(4, page.total)
        assertEquals(3, page.nextOffset)
    }

    @Test fun `library items are the account playlists with filters and paging`() = runTest {
        val p1 = playlist("p1", name = "Mix", count = 12)
        val p2 = playlist("p2", name = "Road", count = 3)
        val fake = FakeAccountLibrary(playlists = listOf(p1, p2))
        val api = YtmAccountLibraryApi(TestBase()) { fake }

        val first = api.library.items(filter = LibraryFilter.ALL, sort = LibrarySort.RECENTS, offset = 0, limit = 1)
        val item = first.items.single()
        assertEquals(p1.uri, item.uri)
        assertEquals(MediaKind.PLAYLIST, item.kind)
        assertEquals("Mix", item.name)
        assertEquals("Owner p1", item.subtitle)
        assertEquals(p1.images, item.images)
        assertFalse(item.pinned)
        assertNull(item.addedAt)
        assertEquals(12, item.count)
        assertEquals("ytmusic:user:owner-p1", item.ownerUri)
        assertEquals(0, first.offset)
        assertEquals(2, first.total)
        assertEquals(1, first.nextOffset)

        val second = api.library.items(filter = LibraryFilter.PLAYLISTS, offset = 1, limit = 1)
        assertEquals(listOf(p2.uri), second.items.map { it.uri })
        assertEquals(1, second.offset)
        assertEquals(2, second.total)
        assertNull(second.nextOffset)

        val reads = fake.playlistReads
        assertTrue(api.library.items(filter = LibraryFilter.ALBUMS).items.isEmpty())
        assertTrue(api.library.items(folderUri = "spotify:user:u:folder:f").items.isEmpty())
        assertEquals(reads, fake.playlistReads)
        val empty = api.library.items(offset = 5, limit = 0)
        assertTrue(empty.items.isEmpty())
        assertEquals(5, empty.offset)
        assertEquals(2, empty.total)
        assertNull(empty.nextOffset)
        assertEquals(reads + 1, fake.playlistReads)
    }

    @Test fun `playlist lookup, rows, editable and mine follow the account`() = runTest {
        val p1 = playlist("p1", count = 2)
        val p2 = playlist("p2")
        val rows = listOf(track("a"), track("b"))
        val fake = FakeAccountLibrary(playlists = listOf(p1, p2), tracksByPlaylist = mapOf(p1.uri to rows))
        val api = YtmAccountLibraryApi(TestBase()) { fake }

        assertEquals(listOf(p1, p2), api.playlists.mine())
        assertEquals(p1, api.playlists.playlist(p1.uri))
        assertTrue(runCatching { api.playlists.playlist("ytmusic:playlist:absent") }.exceptionOrNull() is NoSuchElementException)
        assertTrue(api.playlists.editable().isEmpty())

        val page = api.playlists.tracks(p1.uri, offset = 1, limit = 1)
        assertEquals(listOf(rows[1]), page.items)
        assertEquals(1, page.offset)
        assertEquals(2, page.total)
        assertNull(page.nextOffset)

        assertTrue(runCatching { api.playlists.rename(p1.uri, "Other") }.exceptionOrNull() is NotAvailable)
    }

    @Test fun `sorted tracks read every page of the account playlist`() = runTest {
        val rows = (205 downTo 1).map { track(it.toString().padStart(3, '0')) }
        val uri = "ytmusic:playlist:long"
        val fake = FakeAccountLibrary(tracksByPlaylist = mapOf(uri to rows))
        val api = YtmAccountLibraryApi(TestBase()) { fake }

        val ascending = api.playlists.sortedTracks(uri, PlaylistSort.TITLE, descending = false)
        assertEquals((1..205).map { it.toString().padStart(3, '0') }, ascending.map { it.name })
        assertEquals(listOf(0, 100, 200), fake.offsets)

        fake.offsets.clear()
        val descending = api.playlists.sortedTracks(uri, PlaylistSort.TITLE, descending = true)
        assertEquals((205 downTo 1).map { it.toString().padStart(3, '0') }, descending.map { it.name })
        assertEquals(listOf(0, 100, 200), fake.offsets)
    }

    @Test fun `contains answers playlists from the account and keeps the other uris on the base`() = runTest {
        val p1 = playlist("p1")
        val p2 = playlist("p2")
        val fake = FakeAccountLibrary(playlists = listOf(p1, p2))
        val base = TestBase()
        val api = YtmAccountLibraryApi(base) { fake }

        val queried = listOf(
            "spotify:track:known",
            "ytmusic:playlist:p2",
            "ytmusic:playlist:absent",
            "spotify:track:nope",
            p1.uri,
        )
        assertEquals(listOf(true, true, false, false, true), api.library.contains(queried))
        assertEquals(listOf(listOf("spotify:track:known", "spotify:track:nope")), base.containsCalls)
        assertEquals(1, fake.playlistReads)

        base.containsCalls.clear()
        assertEquals(listOf(true, false), api.library.contains(listOf(p1.uri, "ytmusic:playlist:absent")))
        assertTrue(base.containsCalls.isEmpty())

        fake.failPlaylists = IOException("offline")
        base.containsCalls.clear()
        assertEquals(
            listOf(true, false),
            api.library.contains(listOf("spotify:track:known", "ytmusic:playlist:p1")),
        )
        assertEquals(listOf(listOf("spotify:track:known")), base.containsCalls)
    }

    @Test fun `a provider playlist id keeps its whole uri while a Spotify id stays bare`() {
        assertEquals("ytmusic:playlist:PL123", pageIdOf("ytmusic:playlist:PL123"))
        assertEquals("abc123", pageIdOf("spotify:playlist:abc123"))
    }
}
