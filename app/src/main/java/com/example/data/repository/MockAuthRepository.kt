package com.example.data.repository

import com.example.domain.model.User
import com.example.domain.repository.AuthRepository
import com.example.domain.repository.AuthResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Mock Auth Repository for Stage 1 UI.
 * Anonymous usage is supported by default without forcing login.
 * In Stage 2, real Firebase/OAuth/Backend auth will replace this.
 */
class MockAuthRepository : AuthRepository {

    private val _currentUser = MutableStateFlow<User?>(User.DEFAULT_USER)
    override val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _isAuthenticated = MutableStateFlow(true)
    override val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    override suspend fun login(emailOrUsername: String, password: String): AuthResult {
        delay(600)
        if (emailOrUsername.isBlank() || password.isBlank()) {
            return AuthResult.Error("Please enter your email and password.")
        }
        if (password.length < 6) {
            return AuthResult.Error("Password must be at least 6 characters.")
        }
        val user = User(
            id = "user_${System.currentTimeMillis()}",
            name = if (emailOrUsername.contains("@")) emailOrUsername.substringBefore("@").replaceFirstChar { it.uppercase() } else emailOrUsername,
            email = if (emailOrUsername.contains("@")) emailOrUsername else "$emailOrUsername@mahvpn.app",
            username = emailOrUsername.substringBefore("@").lowercase(),
            isPremium = false,
            memberSince = "August 2026",
            activeDevicesCount = 1,
            isAnonymous = false
        )
        _currentUser.value = user
        _isAuthenticated.value = true
        return AuthResult.Success(user)
    }

    override suspend fun register(
        fullName: String,
        email: String,
        username: String,
        password: String
    ): AuthResult {
        delay(700)
        if (fullName.isBlank() || email.isBlank() || username.isBlank() || password.isBlank()) {
            return AuthResult.Error("All fields are required.")
        }
        if (!email.contains("@")) {
            return AuthResult.Error("Please enter a valid email address.")
        }
        if (password.length < 6) {
            return AuthResult.Error("Password must be at least 6 characters.")
        }
        val user = User(
            id = "user_${System.currentTimeMillis()}",
            name = fullName.trim(),
            email = email.trim(),
            username = username.trim().lowercase(),
            isPremium = false,
            memberSince = "August 2026",
            activeDevicesCount = 1,
            isAnonymous = false
        )
        _currentUser.value = user
        _isAuthenticated.value = true
        return AuthResult.Success(user)
    }

    override suspend fun forgotPassword(email: String): AuthResult {
        delay(500)
        if (email.isBlank() || !email.contains("@")) {
            return AuthResult.Error("Please provide a valid email address.")
        }
        return AuthResult.Success(User.GUEST)
    }

    override suspend fun loginAsGuest() {
        _currentUser.value = User.GUEST
        _isAuthenticated.value = false
    }

    override suspend fun logout() {
        _currentUser.value = null
        _isAuthenticated.value = false
    }
}
