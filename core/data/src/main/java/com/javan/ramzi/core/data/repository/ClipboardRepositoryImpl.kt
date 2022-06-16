package com.javan.ramzi.core.data.repository

import android.content.ClipboardManager
import android.content.ClipData
import android.content.Context
import javax.inject.Inject
import dagger.hilt.android.qualifiers.ApplicationContext

class ClipboardRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : ClipboardRepository {
    override fun copyToClipboard(label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
    }
}
