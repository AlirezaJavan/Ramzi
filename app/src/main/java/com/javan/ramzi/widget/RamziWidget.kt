package com.javan.ramzi.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.javan.ramzi.R
import com.javan.ramzi.services.SmsService
import com.javan.ramzi.ui.MainActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RamziWidget : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        appWidgetIds.forEach { updateWidget(context, appWidgetManager, it) }
    }

    companion object {
        fun notifyUpdate(context: Context) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, RamziWidget::class.java))
            if (ids.isNotEmpty()) RamziWidget().onUpdate(context, manager, ids)
        }

        private fun updateWidget(
            context: Context,
            manager: AppWidgetManager,
            widgetId: Int,
        ) {
            val prefs = context.getSharedPreferences("ramzi_widget", Context.MODE_PRIVATE)
            val lastCode = prefs.getString("last_otp", null)
            val lastTime = prefs.getLong("last_otp_time", 0L)

            val views = RemoteViews(context.packageName, R.layout.widget_ramzi)
            views.setTextViewText(R.id.widget_code, lastCode ?: "---")
            views.setTextViewText(R.id.widget_status, if (SmsService.isRunning) "● فعال" else "○ غیرفعال")
            views.setTextViewText(
                R.id.widget_time,
                if (lastTime > 0L) SimpleDateFormat("HH:mm - dd/MM", Locale.getDefault()).format(Date(lastTime)) else "",
            )

            val launchIntent = Intent(context, MainActivity::class.java)
            val pendingIntent = PendingIntent.getActivity(context, 0, launchIntent, PendingIntent.FLAG_IMMUTABLE)
            views.setOnClickPendingIntent(R.id.widget_root, pendingIntent)

            manager.updateAppWidget(widgetId, views)
        }
    }
}
