package com.music.spotui.di

import app.myspoti.ytmusic.YtmAccount
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.coroutines.yield

/**
 * Loads YouTube Music's hidden page once the host is attached and the account is signed in: the
 * page's script then tells the API the web app's version, language and country. A load waits for
 * a new page's "ready" (not one from an earlier page that stayed marked ready).
 */
internal class YtmPageLoader(
    private val account: () -> YtmAccount,
    private val scope: CoroutineScope,
    private val log: (String) -> Unit = {},
    private val timeoutMs: Long = 30_000L,
) {
    private var job: Job? = null
    @Volatile private var loaded = false

    val isLoaded: Boolean get() = loaded

    /** Starts loading the page unless it is loaded already or a load is under way. */
    fun ensureLoaded() {
        if (loaded || job?.isActive == true) return
        job = scope.launch {
            try {
                // The host attaches the page on the main queue: let it run before opening the page.
                yield()
                val a = account()
                val before = a.bridge.generation
                a.open()
                val ready = withTimeoutOrNull(timeoutMs) {
                    a.bridge.ready.first { it && a.bridge.generation > before }
                }
                if (ready == true) {
                    loaded = true
                    log("page ready")
                } else {
                    log("page not ready after ${timeoutMs} ms")
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                log("page load failed: ${e.javaClass.simpleName}${e.message?.let { " $it" }.orEmpty()}")
            }
        }
    }

    /** Cancels a load under way and forgets the page (signed out, provider changed, new session). */
    fun reset() {
        job?.cancel()
        job = null
        loaded = false
    }
}
