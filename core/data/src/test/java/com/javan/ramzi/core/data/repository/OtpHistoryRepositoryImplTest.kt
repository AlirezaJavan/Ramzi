package com.javan.ramzi.core.data.repository

import com.javan.ramzi.core.data.db.OtpDao
import com.javan.ramzi.core.data.db.OtpEntry
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class OtpHistoryRepositoryImplTest {

    private val dao: OtpDao = mockk(relaxed = true)
    private lateinit var repository: OtpHistoryRepositoryImpl
    private val fakeFlow = MutableSharedFlow<List<OtpEntry>>(replay = 1)

    @Before
    fun setUp() {
        every { dao.getAll() } returns fakeFlow
        repository = OtpHistoryRepositoryImpl(dao)
    }

    @Test
    fun `save inserts OtpEntry with correct code and sender`() = runTest {
        repository.save("123456", "BankSender")

        coVerify(exactly = 1) {
            dao.insert(match { it.code == "123456" && it.sender == "BankSender" })
        }
    }

    @Test
    fun `save generates entry with default id zero`() = runTest {
        repository.save("654321", "SMS")

        coVerify { dao.insert(match { it.id == 0L }) }
    }

    @Test
    fun `getHistory returns flow from dao`() = runTest {
        val entries = listOf(OtpEntry(id = 1, code = "111111", sender = "X"))
        fakeFlow.emit(entries)

        val result = repository.getHistory().first()

        assertEquals(entries, result)
    }

    @Test
    fun `getHistory emits multiple updates`() = runTest {
        val first = listOf(OtpEntry(id = 1, code = "111111", sender = "A"))
        val second = listOf(
            OtpEntry(id = 2, code = "222222", sender = "B"),
            OtpEntry(id = 1, code = "111111", sender = "A"),
        )

        fakeFlow.emit(first)
        assertEquals(first, repository.getHistory().first())

        fakeFlow.emit(second)
        assertEquals(second, repository.getHistory().first())
    }

    @Test
    fun `clear calls dao clearAll`() = runTest {
        repository.clear()

        coVerify(exactly = 1) { dao.clearAll() }
    }

    @Test
    fun `save does not call clear`() = runTest {
        repository.save("000000", "S")

        coVerify(exactly = 0) { dao.clearAll() }
    }

    @Test
    fun `clear does not call insert`() = runTest {
        repository.clear()

        coVerify(exactly = 0) { dao.insert(any()) }
    }
}
