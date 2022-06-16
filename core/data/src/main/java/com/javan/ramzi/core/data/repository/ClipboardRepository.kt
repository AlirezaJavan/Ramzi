package com.javan.ramzi.core.data.repository

interface ClipboardRepository {
    fun copyToClipboard(label: String, text: String)
}
