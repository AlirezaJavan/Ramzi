package com.javan.ramzi.core.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "otp_history")
data class OtpEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val code: String,
    val sender: String,
    val timestamp: Long = System.currentTimeMillis()
)
