package com.javan.ramzi.core.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ExtractCodeFromSmsUseCaseTest {

    private val useCase = ExtractCodeFromSmsUseCase()

    @Test
    fun `extracts code from message with رمز پويا keyword`() {
        assertEquals("123456", useCase("رمز پويا شما: 123456"))
    }

    @Test
    fun `extracts code from message with رمز دوم keyword`() {
        assertEquals("987654", useCase("رمز دوم: 987654"))
    }

    @Test
    fun `extracts code from message with رمز پویا keyword`() {
        assertEquals("112233", useCase("رمز پویا: 112233"))
    }

    @Test
    fun `extracts code from message with standalone رمز keyword`() {
        assertEquals("445566", useCase("رمز شما: 445566"))
    }

    @Test
    fun `returns null when no keyword present`() {
        assertNull(useCase("Hello, your code is 123456"))
    }

    @Test
    fun `returns null when keyword present but no digits`() {
        assertNull(useCase("رمز پويا: abc"))
    }

    @Test
    fun `returns null for empty message`() {
        assertNull(useCase(""))
    }

    @Test
    fun `extracts only digits from line containing keyword`() {
        assertEquals("654321", useCase("رمز پويا شما جهت ورود: 654321 است"))
    }

    @Test
    fun `extracts code from multiline message`() {
        val message = "بانک ملی\nرمز پويا: 777888\nاعتبار ۵ دقیقه"
        assertEquals("777888", useCase(message))
    }

    @Test
    fun `does not extract code from non-keyword line in multiline message`() {
        val message = "بانک ملی\nکد پیگیری: 999000"
        assertNull(useCase(message))
    }

    @Test
    fun `extracts code when keyword is in the middle of sentence`() {
        assertEquals("321321", useCase("لطفا رمز پويا خود را وارد کنید: 321321"))
    }
}
