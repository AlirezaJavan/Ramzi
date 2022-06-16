package com.javan.ramzi.core.data.di

import android.content.Context
import androidx.room.Room
import com.javan.ramzi.core.data.db.OtpDao
import com.javan.ramzi.core.data.db.OtpDatabase
import com.javan.ramzi.core.data.repository.ClipboardRepository
import com.javan.ramzi.core.data.repository.ClipboardRepositoryImpl
import com.javan.ramzi.core.data.repository.OtpHistoryRepository
import com.javan.ramzi.core.data.repository.OtpHistoryRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds @Singleton
    abstract fun bindClipboardRepository(impl: ClipboardRepositoryImpl): ClipboardRepository

    @Binds @Singleton
    abstract fun bindOtpHistoryRepository(impl: OtpHistoryRepositoryImpl): OtpHistoryRepository

    companion object {
        @Provides @Singleton
        fun provideOtpDatabase(@ApplicationContext context: Context): OtpDatabase =
            Room.databaseBuilder(context, OtpDatabase::class.java, "otp_history.db").build()

        @Provides @Singleton
        fun provideOtpDao(database: OtpDatabase): OtpDao = database.otpDao()
    }
}
