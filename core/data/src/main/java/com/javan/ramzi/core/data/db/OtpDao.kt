package com.javan.ramzi.core.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OtpDao {
    @Insert
    suspend fun insert(entry: OtpEntry)

    @Query("SELECT * FROM otp_history ORDER BY timestamp DESC LIMIT 50")
    fun getAll(): Flow<List<OtpEntry>>

    @Query("DELETE FROM otp_history")
    suspend fun clearAll()
}
