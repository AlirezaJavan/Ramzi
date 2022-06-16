package com.javan.ramzi.core.notifications

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        const val CHANNEL_ID = "ramzi_service_channel"
        const val OTP_CHANNEL_ID = "ramzi_otp_channel"
        const val NOTIFICATION_ID = 1245
        const val OTP_NOTIFICATION_ID = 1246
    }

    fun createNotification(): Notification {
        createServiceChannel()
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)
        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setOngoing(true)
            .setContentTitle("رمزیاب فعال است")
            .setContentText("در حال پایش پیامک‌های رمز یک‌بار مصرف...")
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentIntent(pendingIntent)
            .setSilent(true)
            .build()
    }

    fun createOtpNotification(code: String, copyAction: PendingIntent? = null): Notification {
        createOtpChannel()
        val builder = NotificationCompat.Builder(context, OTP_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("رمز یک‌بار مصرف")
            .setContentText(code)
            .setStyle(NotificationCompat.BigTextStyle().bigText(code))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
        if (copyAction != null) {
            builder.addAction(android.R.drawable.ic_menu_share, "کپی مجدد", copyAction)
        }
        return builder.build()
    }

    private fun createServiceChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(CHANNEL_ID, "سرویس رمزیاب", NotificationManager.IMPORTANCE_LOW).apply {
                description = "سرویس پس‌زمینه برای پایش پیامک‌های رمز"
                setShowBadge(false)
                setSound(null, null)
            }
            notificationManager().createNotificationChannel(channel)
        }
    }

    private fun createOtpChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(OTP_CHANNEL_ID, "رمزهای یک‌بار مصرف", NotificationManager.IMPORTANCE_HIGH).apply {
                description = "اعلان رمزهای یک‌بار مصرف دریافتی"
                setShowBadge(true)
            }
            notificationManager().createNotificationChannel(channel)
        }
    }

    private fun notificationManager() =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
}
