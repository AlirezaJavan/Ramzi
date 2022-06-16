package com.javan.ramzi.core.common

import java.util.Locale

fun String.containsAnyOfIgnoreCase(keywords: List<String>): Boolean {
    val lowercased = this.lowercase(Locale.getDefault())
    return keywords.any { lowercased.contains(it.lowercase(Locale.getDefault())) }
}
