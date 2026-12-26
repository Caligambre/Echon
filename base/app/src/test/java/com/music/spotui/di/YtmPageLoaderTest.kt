package com.music.spotui.di

import app.myspoti.web.PageHost
import app.myspoti.web.SessionCookies
import app.myspoti.ytmusic.Ytm
import app.myspoti.ytmusic.YtmAccount
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import okhttp3.OkHttpClient
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class YtmPageLoaderTest {
    private class FakeHost : PageHost, SessionCookies {
        override val messages = MutableSharedFlow<String>(extraBufferCapacity = 16)
        override val loads = MutableSharedFlow<String>(extraBufferCapacity = 4)
        override val gone = MutableSharedFlow<Unit>(extraBufferCapacity = 4)
        val navigations = ArrayList<String>()
        val scripts = ArrayList<String>()
        var failNavigate: Exception? = null
        var cookie: String? = "SAPISID=test"
        var clears = 0

        override suspend fun evaluate(script: String) {
            scripts += script
        }

        override suspend fun navigate(url: String) {
            navigations += url
            failNavigate?.let { throw it }
        }

        override suspend fun header(url: String): String? = cookie

        override suspend fun clear() {
            clears++
            cookie = null
        }
    }

    private fun TestScope.settle() {
        runCurrent()
        runCurrent()
    }

    private suspend fun FakeHost.ready(page: Int, signedIn: Boolean = true, version: String = "1.20260101.00.00") {
        messages.emit("""{"type":"ready","page":$page,"signedIn":$signedIn,"clientVersion":"$version","hl":"fr","gl":"FR"}""")
    }

    @Test fun `loads the page once and marks it loaded when the new page is ready`() = runTest {
        val host = FakeHost()
        val account = YtmAccount(host, host, OkHttpClient(), backgroundScope)
        val logs = ArrayList<String>()
        val loader = YtmPageLoader({ account }, backgroundScope, { logs += it }, timeoutMs = 1_000)

        loader.ensureLoaded()
        settle()
        assertEquals(listOf(Ytm.HOME_URL), host.navigations)
        assertFalse(loader.isLoaded)

        loader.ensureLoaded()
        settle()
        assertEquals(1, host.navigations.size)

        host.loads.emit(Ytm.HOME_URL)
        settle()
        assertEquals(1, account.bridge.generation)
        assertFalse(account.bridge.ready.value)
        assertFalse(loader.isLoaded)

        host.ready(page = 1)
        settle()
        assertTrue(loader.isLoaded)
        assertTrue(account.bridge.ready.value)
        assertEquals("1.20260101.00.00", account.page.pageInfo("clientVersion"))
        assertEquals(true, account.page.signedIn)
        assertTrue(logs.contains("page ready"))

        loader.ensureLoaded()
        settle()
        assertEquals(1, host.navigations.size)
    }

    @Test fun `a ready from the page that was there before the load does not count`() = runTest {
        val host = FakeHost()
        val account = YtmAccount(host, host, OkHttpClient(), backgroundScope)
        host.loads.emit(Ytm.HOME_URL)
        settle()
        host.ready(page = 1)
        settle()
        assertTrue(account.bridge.ready.value)

        val loader = YtmPageLoader({ account }, backgroundScope, timeoutMs = 1_000)
        loader.ensureLoaded()
        settle()
        assertEquals(1, host.navigations.size)
        assertFalse(loader.isLoaded)

        host.loads.emit(Ytm.HOME_URL)
        settle()
        assertEquals(2, account.bridge.generation)
        host.ready(page = 1)
        settle()
        assertFalse(account.bridge.ready.value)
        assertFalse(loader.isLoaded)

        host.ready(page = 2)
        settle()
        assertTrue(loader.isLoaded)
        assertTrue(account.bridge.ready.value)
    }

    @Test fun `a page that never answers times out and is opened again on the next attempt`() = runTest {
        val host = FakeHost()
        val account = YtmAccount(host, host, OkHttpClient(), backgroundScope)
        val logs = ArrayList<String>()
        val loader = YtmPageLoader({ account }, backgroundScope, { logs += it }, timeoutMs = 1_000)

        loader.ensureLoaded()
        settle()
        assertEquals(1, host.navigations.size)
        assertFalse(loader.isLoaded)

        advanceTimeBy(1_000)
        settle()
        assertFalse(loader.isLoaded)
        assertTrue(logs.contains("page not ready after 1000 ms"))

        loader.ensureLoaded()
        settle()
        assertEquals(2, host.navigations.size)
        host.loads.emit(Ytm.HOME_URL)
        settle()
        host.ready(page = 2)
        settle()
        assertTrue(loader.isLoaded)
    }

    @Test fun `reset forgets the page and a stale ready is not taken after it`() = runTest {
        val host = FakeHost()
        val account = YtmAccount(host, host, OkHttpClient(), backgroundScope)
        val loader = YtmPageLoader({ account }, backgroundScope, timeoutMs = 30_000)

        loader.ensureLoaded()
        settle()
        assertEquals(1, host.navigations.size)
        loader.reset()
        assertFalse(loader.isLoaded)

        host.loads.emit(Ytm.HOME_URL)
        settle()
        host.ready(page = 2)
        settle()
        assertFalse(loader.isLoaded)
        assertTrue(account.bridge.ready.value)

        loader.ensureLoaded()
        settle()
        assertEquals(2, host.navigations.size)
        assertFalse(loader.isLoaded)

        host.loads.emit(Ytm.HOME_URL)
        settle()
        host.ready(page = 3)
        settle()
        assertTrue(loader.isLoaded)

        loader.reset()
        settle()
        assertFalse(loader.isLoaded)
        loader.ensureLoaded()
        settle()
        assertEquals(3, host.navigations.size)
    }

    @Test fun `a failure to open the page is logged and a later attempt tries again`() = runTest {
        val host = FakeHost().apply { failNavigate = IOException("boom") }
        val account = YtmAccount(host, host, OkHttpClient(), backgroundScope)
        val logs = ArrayList<String>()
        val loader = YtmPageLoader({ account }, backgroundScope, { logs += it }, timeoutMs = 1_000)

        loader.ensureLoaded()
        settle()
        assertFalse(loader.isLoaded)
        assertTrue(logs.contains("page load failed: IOException boom"))

        host.failNavigate = null
        loader.ensureLoaded()
        settle()
        assertEquals(2, host.navigations.size)
        host.loads.emit(Ytm.HOME_URL)
        settle()
        host.ready(page = 1)
        settle()
        assertTrue(loader.isLoaded)
    }
}
