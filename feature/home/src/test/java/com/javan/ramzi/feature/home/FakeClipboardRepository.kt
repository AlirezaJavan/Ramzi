package com.javan.ramzi.feature.home

import com.javan.ramzi.core.data.repository.ClipboardRepository

class FakeClipboardRepository : ClipboardRepository {
    val clips = mutableListOf<Pair<String, String>>()
    var lastLabel: String? = null
    var lastText: String? = null

    override fun copyToClipboard(label: String, text: String) {
        lastLabel = label
        lastText = text
        clips.add(label to text)
    }
}
