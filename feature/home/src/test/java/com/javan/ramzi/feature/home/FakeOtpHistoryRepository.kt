package com.javan.ramzi.feature.home

import com.javan.ramzi.core.data.db.OtpEntry
import com.javan.ramzi.core.data.repository.OtpHistoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow

class FakeOtpHistoryRepository : OtpHistoryRepository {

    private val _flow = MutableSharedFlow<List<OtpEntry>>(replay = 1)
    val saved = mutableListOf<OtpEntry>()
    var cleared = false

    suspend fun emit(list: List<OtpEntry>) = _flow.emit(list)

    override suspend fun save(code: String, sender: String) {
        saved.add(OtpEntry(code = code, sender = sender))
    }

    override fun getHistory(): Flow<List<OtpEntry>> = _flow

    override suspend fun clear() {
        cleared = true
        saved.clear()
    }
}
