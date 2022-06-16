package com.javan.ramzi.core.data.repository

import com.javan.ramzi.core.data.db.OtpEntry
import kotlinx.coroutines.flow.Flow

interface OtpHistoryRepository {
    suspend fun save(code: String, sender: String)
    fun getHistory(): Flow<List<OtpEntry>>
    suspend fun clear()
}
