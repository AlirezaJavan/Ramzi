package com.javan.ramzi.feature.home

import com.javan.ramzi.core.data.db.OtpEntry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HistoryViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: FakeOtpHistoryRepository
    private lateinit var clipboard: FakeClipboardRepository
    private lateinit var viewModel: HistoryViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = FakeOtpHistoryRepository()
        clipboard = FakeClipboardRepository()
        viewModel = HistoryViewModel(repository, clipboard)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `history is empty on init`() = runTest {
        advanceUntilIdle()
        assertTrue(viewModel.history.value.isEmpty())
    }

    @Test
    fun `history reflects entries added to repository`() = runTest {
        repository.emit(listOf(OtpEntry(id = 1, code = "123456", sender = "Bank")))
        advanceUntilIdle()
        assertEquals(1, viewModel.history.value.size)
        assertEquals("123456", viewModel.history.value[0].code)
    }

    @Test
    fun `history updates when new entries are added`() = runTest {
        repository.emit(listOf(OtpEntry(id = 1, code = "111111", sender = "A")))
        advanceUntilIdle()
        assertEquals(1, viewModel.history.value.size)

        repository.emit(listOf(
            OtpEntry(id = 2, code = "222222", sender = "B"),
            OtpEntry(id = 1, code = "111111", sender = "A"),
        ))
        advanceUntilIdle()
        assertEquals(2, viewModel.history.value.size)
    }

    @Test
    fun `copy puts code on clipboard`() = runTest {
        viewModel.copy("987654")
        assertEquals("987654", clipboard.lastText)
    }

    @Test
    fun `copy sets correct clipboard label`() = runTest {
        viewModel.copy("111222")
        assertEquals("رمز یک‌بار مصرف", clipboard.lastLabel)
    }

    @Test
    fun `copy multiple times records last entry`() = runTest {
        viewModel.copy("111111")
        viewModel.copy("222222")
        assertEquals("222222", clipboard.lastText)
        assertEquals(2, clipboard.clips.size)
    }

    @Test
    fun `clear delegates to repository`() = runTest {
        repository.emit(listOf(OtpEntry(id = 1, code = "123456", sender = "X")))
        advanceUntilIdle()

        viewModel.clear()
        advanceUntilIdle()

        assertTrue(repository.cleared)
    }

    @Test
    fun `clear does not affect clipboard`() = runTest {
        viewModel.copy("555555")
        viewModel.clear()
        advanceUntilIdle()

        assertEquals("555555", clipboard.lastText)
    }

    @Test
    fun `copy does not clear history`() = runTest {
        repository.emit(listOf(OtpEntry(id = 1, code = "123456", sender = "B")))
        advanceUntilIdle()

        viewModel.copy("123456")
        advanceUntilIdle()

        assertEquals(1, viewModel.history.value.size)
    }

    @Test
    fun `clipboard is not touched on init`() {
        assertNull(clipboard.lastText)
    }
}
