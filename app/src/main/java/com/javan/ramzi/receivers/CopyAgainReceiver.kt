package com.javan.ramzi.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.javan.ramzi.core.data.repository.ClipboardRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class CopyAgainReceiver : BroadcastReceiver() {
    @Inject lateinit var clipboardRepository: ClipboardRepository

    override fun onReceive(
        context: Context,
        intent: Intent,
    ) {
        val code = intent.getStringExtra(EXTRA_CODE) ?: return
        clipboardRepository.copyToClipboard("رمز یک‌بار مصرف", code)
    }

    companion object {
        const val ACTION = "com.javan.ramzi.COPY_AGAIN"
        const val EXTRA_CODE = "extra_code"
    }
}
