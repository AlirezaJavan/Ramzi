package com.javan.ramzi.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.javan.ramzi.core.data.db.OtpEntry
import com.javan.ramzi.core.data.repository.ClipboardRepository
import com.javan.ramzi.core.data.repository.OtpHistoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel
    @Inject
    constructor(
        private val repository: OtpHistoryRepository,
        private val clipboardRepository: ClipboardRepository,
    ) : ViewModel() {
        val history: StateFlow<List<OtpEntry>> =
            repository
                .getHistory()
                .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

        fun copy(code: String) {
            clipboardRepository.copyToClipboard("رمز یک‌بار مصرف", code)
        }

        fun clear() {
            viewModelScope.launch { repository.clear() }
        }
    }
