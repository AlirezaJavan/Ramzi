package com.javan.ramzi.core.common

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StringExtensionsTest {

    @Test
    fun `returns true when string contains keyword`() {
        assertTrue("Hello World".containsAnyOfIgnoreCase(listOf("world")))
    }

    @Test
    fun `is case insensitive for latin characters`() {
        assertTrue("HELLO WORLD".containsAnyOfIgnoreCase(listOf("hello")))
    }

    @Test
    fun `returns false when no keyword matches`() {
        assertFalse("Hello World".containsAnyOfIgnoreCase(listOf("foo", "bar")))
    }

    @Test
    fun `returns true when any one of multiple keywords matches`() {
        assertTrue("رمز پويا: 1234".containsAnyOfIgnoreCase(listOf("other", "رمز پويا")))
    }

    @Test
    fun `returns false for empty keyword list`() {
        assertFalse("Hello World".containsAnyOfIgnoreCase(emptyList()))
    }

    @Test
    fun `returns true for Persian OTP keyword`() {
        assertTrue("رمز دوم شما 123456".containsAnyOfIgnoreCase(listOf("رمز دوم")))
    }

    @Test
    fun `returns true for Persian dynamic password keyword`() {
        assertTrue("رمز پویا: 654321".containsAnyOfIgnoreCase(listOf("رمز پویا")))
    }

    @Test
    fun `returns false for empty string`() {
        assertFalse("".containsAnyOfIgnoreCase(listOf("keyword")))
    }

    @Test
    fun `returns true for partial keyword match`() {
        assertTrue("your رمز is ready".containsAnyOfIgnoreCase(listOf("رمز")))
    }
}
