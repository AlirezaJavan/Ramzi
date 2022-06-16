package com.javan.ramzi.feature.home

import androidx.lifecycle.ViewModel
import com.javan.ramzi.core.notifications.SmsServiceManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val smsServiceManager: SmsServiceManager
) : ViewModel() {

    private val _isServiceEnabled = MutableStateFlow(smsServiceManager.isRunning())
    val isServiceEnabled: StateFlow<Boolean> = _isServiceEnabled.asStateFlow()

    fun toggleService(enabled: Boolean) {
        _isServiceEnabled.value = enabled
        if (enabled) {
            smsServiceManager.startService()
        } else {
            smsServiceManager.stopService()
        }
    }
}
