package com.example.presentation.onboarding

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class OnboardingPage(
    val title: String,
    val description: String,
    val drawableRes: Int
)

class OnboardingViewModel : ViewModel() {
    private val _currentPage = MutableStateFlow(0)
    val currentPage: StateFlow<Int> = _currentPage.asStateFlow()

    fun nextPage(): Boolean {
        if (_currentPage.value < 2) {
            _currentPage.value += 1
            return false
        }
        return true
    }

    fun setPage(page: Int) {
        if (page in 0..2) {
            _currentPage.value = page
        }
    }
}
