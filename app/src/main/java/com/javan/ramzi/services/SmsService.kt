package com.javan.ramzi.services

import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.provider.Telephony
import android.widget.Toast
import androidx.core.app.ServiceCompat
import androidx.core.content.edit
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.javan.ramzi.core.common.di.IoDispatcher
import com.javan.ramzi.core.common.di.MainDispatcher
import com.javan.ramzi.core.data.repository.ClipboardRepository
import com.javan.ramzi.core.data.repository.OtpHistoryRepository
import com.javan.ramzi.core.domain.ExtractCodeFromSmsUseCase
import com.javan.ramzi.core.notifications.NotificationHelper
import com.javan.ramzi.core.notifications.SyncServiceWorker
import com.javan.ramzi.receivers.CopyAgainReceiver
import com.javan.ramzi.widget.RamziWidget
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@AndroidEntryPoint
class SmsService : Service() {
    @Inject lateinit var notificationHelper: NotificationHelper

    @Inject lateinit var extractCodeFromSmsUseCase: ExtractCodeFromSmsUseCase

    @Inject lateinit var clipboardRepository: ClipboardRepository

    @Inject lateinit var otpHistoryRepository: OtpHistoryRepository

    @Inject @IoDispatcher
    lateinit var ioDispatcher: CoroutineDispatcher

    @Inject @MainDispatcher
    lateinit var mainDispatcher: CoroutineDispatcher

    private lateinit var serviceScope: CoroutineScope
    private var smsReceiver: SmsReceiver? = null

    companion object {
        const val SMS_RECEIVED = "android.provider.Telephony.SMS_RECEIVED"

        @Volatile var isRunning = false
    }

    override fun onCreate() {
        super.onCreate()
        isRunning = true
        serviceScope = CoroutineScope(ioDispatcher + SupervisorJob())
        ServiceCompat.startForeground(
            this,
            NotificationHelper.NOTIFICATION_ID,
            notificationHelper.createNotification(),
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                @Suppress("InlinedApi")
                ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            } else {
                0
            },
        )
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int,
    ): Int {
        registerSmsReceiver()
        return START_STICKY
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        WorkManager
            .getInstance(applicationContext)
            .enqueue(
                OneTimeWorkRequestBuilder<SyncServiceWorker>()
                    .setInitialDelay(1, TimeUnit.SECONDS)
                    .build(),
            )
        super.onTaskRemoved(rootIntent)
    }

    private fun registerSmsReceiver() {
        if (smsReceiver != null) return
        smsReceiver = SmsReceiver()
        val filter = IntentFilter(SMS_RECEIVED).apply { priority = 999 }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(smsReceiver, filter, RECEIVER_EXPORTED)
        } else {
            @Suppress("UnspecifiedRegisterReceiverFlag")
            registerReceiver(smsReceiver, filter)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        isRunning = false
        serviceScope.cancel()
        smsReceiver?.let { unregisterReceiver(it) }
        smsReceiver = null
    }

    override fun onBind(intent: Intent?): IBinder? = null

    inner class SmsReceiver : BroadcastReceiver() {
        override fun onReceive(
            context: Context,
            intent: Intent,
        ) {
            if (intent.action == SMS_RECEIVED) processSms(intent)
        }
    }

    fun processSms(intent: Intent) {
        val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent) ?: return
        if (messages.isEmpty()) return
        val body = messages.joinToString("") { it.displayMessageBody.orEmpty() }
        val sender = messages.firstOrNull()?.originatingAddress.orEmpty()

        serviceScope.launch {
            val code = extractCodeFromSmsUseCase(body)
            if (code != null) {
                otpHistoryRepository.save(code, sender)
                saveLastOtpToPrefs(code)

                val copyIntent =
                    Intent(CopyAgainReceiver.ACTION).apply {
                        setPackage(packageName)
                        putExtra(CopyAgainReceiver.EXTRA_CODE, code)
                    }
                val copyPendingIntent =
                    PendingIntent.getBroadcast(
                        applicationContext,
                        0,
                        copyIntent,
                        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
                    )

                withContext(mainDispatcher) {
                    clipboardRepository.copyToClipboard("رمز یک‌بار مصرف", code)
                    (getSystemService(NOTIFICATION_SERVICE) as NotificationManager)
                        .notify(NotificationHelper.OTP_NOTIFICATION_ID, notificationHelper.createOtpNotification(code, copyPendingIntent))
                    Toast.makeText(applicationContext, "رمز کپی شد: $code", Toast.LENGTH_LONG).show()
                }

                RamziWidget.notifyUpdate(applicationContext)
            }
        }
    }

    private fun saveLastOtpToPrefs(code: String) {
        getSharedPreferences("ramzi_widget", MODE_PRIVATE).edit {
            putString("last_otp", code)
            putLong("last_otp_time", System.currentTimeMillis())
        }
    }
}
