package com.javan.ramzi.core.data.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [OtpEntry::class], version = 1, exportSchema = false)
abstract class OtpDatabase : RoomDatabase() {
    abstract fun otpDao(): OtpDao
}
