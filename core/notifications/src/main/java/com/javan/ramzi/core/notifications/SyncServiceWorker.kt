package com.javan.ramzi.core.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent

class SyncServiceWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface WorkerEntryPoint {
        fun smsServiceManager(): SmsServiceManager
    }

    override suspend fun doWork(): Result {
        EntryPointAccessors.fromApplication(applicationContext, WorkerEntryPoint::class.java)
            .smsServiceManager()
            .startService()
        return Result.success()
    }
}
