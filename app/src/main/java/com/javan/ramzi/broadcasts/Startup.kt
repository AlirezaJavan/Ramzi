package com.javan.ramzi.broadcasts

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.javan.ramzi.core.notifications.SmsServiceManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class Startup : BroadcastReceiver() {
    @Inject
    lateinit var smsServiceManager: SmsServiceManager

    override fun onReceive(
        context: Context,
        intent: Intent,
    ) {
        val action = intent.action
        if (action == Intent.ACTION_BOOT_COMPLETED || action == "android.intent.action.QUICKBOOT_POWERON") {
            smsServiceManager.startService()
        }
    }
}
