package com.javan.ramzi.application

import android.app.Application
import android.content.Context
import dagger.hilt.android.HiltAndroidApp
import org.acra.ACRA
import org.acra.config.CoreConfigurationBuilder
import org.acra.config.mailSender

@HiltAndroidApp
class App : Application() {
    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
        ACRA.init(
            app = this,
            builder =
                CoreConfigurationBuilder().apply {
                    mailSender {
                        mailTo = "alireza.javan10@gmail.com"
                        subject = "RamzYab Crash Report"
                        reportAsFile = true
                    }
                },
        )
    }
}
