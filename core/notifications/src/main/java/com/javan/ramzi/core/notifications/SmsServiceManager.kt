package com.javan.ramzi.core.notifications

interface SmsServiceManager {
    fun startService()
    fun stopService()
    fun isRunning(): Boolean
}
