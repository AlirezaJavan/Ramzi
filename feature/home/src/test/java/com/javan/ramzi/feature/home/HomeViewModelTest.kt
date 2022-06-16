package com.javan.ramzi.feature.home

import com.javan.ramzi.core.notifications.SmsServiceManager
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val smsServiceManager: SmsServiceManager = mockk(relaxed = true)
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        every { smsServiceManager.isRunning() } returns false
        viewModel = HomeViewModel(smsServiceManager)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state reflects service not running`() = runTest {
        assertFalse(viewModel.isServiceEnabled.value)
    }

    @Test
    fun `initial state reflects service already running`() = runTest {
        every { smsServiceManager.isRunning() } returns true
        val vm = HomeViewModel(smsServiceManager)
        assertTrue(vm.isServiceEnabled.value)
    }

    @Test
    fun `toggleService true sets state to enabled and starts service`() = runTest {
        viewModel.toggleService(true)

        assertTrue(viewModel.isServiceEnabled.value)
        verify(exactly = 1) { smsServiceManager.startService() }
    }

    @Test
    fun `toggleService false sets state to disabled and stops service`() = runTest {
        viewModel.toggleService(true)
        viewModel.toggleService(false)

        assertFalse(viewModel.isServiceEnabled.value)
        verify(exactly = 1) { smsServiceManager.stopService() }
    }

    @Test
    fun `startService is not called when toggling off`() = runTest {
        viewModel.toggleService(false)

        verify(exactly = 0) { smsServiceManager.startService() }
    }

    @Test
    fun `stopService is not called when toggling on`() = runTest {
        viewModel.toggleService(true)

        verify(exactly = 0) { smsServiceManager.stopService() }
    }

    @Test
    fun `multiple toggles update state correctly`() = runTest {
        viewModel.toggleService(true)
        assertTrue(viewModel.isServiceEnabled.value)

        viewModel.toggleService(false)
        assertFalse(viewModel.isServiceEnabled.value)

        viewModel.toggleService(true)
        assertTrue(viewModel.isServiceEnabled.value)
    }

    @Test
    fun `each toggle calls the correct service method`() = runTest {
        viewModel.toggleService(true)
        viewModel.toggleService(false)
        viewModel.toggleService(true)

        verify(exactly = 2) { smsServiceManager.startService() }
        verify(exactly = 1) { smsServiceManager.stopService() }
    }
}
