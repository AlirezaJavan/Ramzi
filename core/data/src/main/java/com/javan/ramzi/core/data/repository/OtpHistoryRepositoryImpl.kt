package com.javan.ramzi.core.data.repository

import com.javan.ramzi.core.data.db.OtpDao
import com.javan.ramzi.core.data.db.OtpEntry
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OtpHistoryRepositoryImpl @Inject constructor(
    private val dao: OtpDao
) : OtpHistoryRepository {
    override suspend fun save(code: String, sender: String) = dao.insert(OtpEntry(code = code, sender = sender))
    override fun getHistory(): Flow<List<OtpEntry>> = dao.getAll()
    override suspend fun clear() = dao.clearAll()
}
