package com.javan.ramzi.core.domain

import com.javan.ramzi.core.common.containsAnyOfIgnoreCase
import javax.inject.Inject

class ExtractCodeFromSmsUseCase @Inject constructor() {
    private val keywords = listOf("رمز دوم", "رمز پويا", "رمز پویا", "رمز")

    operator fun invoke(message: String): String? {
        if (message.containsAnyOfIgnoreCase(keywords)) {
            val messageLines = message.split("\n").toTypedArray()
            val targetLine = messageLines.firstOrNull { it.containsAnyOfIgnoreCase(keywords) }
            val code = targetLine?.filter { it.isDigit() }
            return if (!code.isNullOrEmpty()) code else null
        }
        return null
    }
}
