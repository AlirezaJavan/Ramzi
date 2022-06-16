package com.javan.ramzi.core.notifications

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SmsServiceManagerImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : SmsServiceManager {

    override fun startService() {
        val intent = Intent("com.javan.ramzi.START_SMS_SERVICE").apply {
            setPackage(context.packageName)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
        scheduleKeepAlive()
    }

    override fun stopService() {
        WorkManager.getInstance(context).cancelUniqueWork(KEEPALIVE_WORK_NAME)
        val intent = Intent("com.javan.ramzi.START_SMS_SERVICE").apply {
            setPackage(context.packageName)
        }
        context.stopService(intent)
    }

    private fun scheduleKeepAlive() {
        val request = PeriodicWorkRequestBuilder<SyncServiceWorker>(15, TimeUnit.MINUTES).build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            KEEPALIVE_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    @Suppress("DEPRECATION")
    override fun isRunning(): Boolean {
        val manager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return manager.getRunningServices(Int.MAX_VALUE)
            .any { it.service.className == SMS_SERVICE_CLASS }
    }

    companion object {
        private const val KEEPALIVE_WORK_NAME = "ramzi_sms_service_keepalive"
        private const val SMS_SERVICE_CLASS = "com.javan.ramzi.services.SmsService"
    }
}
