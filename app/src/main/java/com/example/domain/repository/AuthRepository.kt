package com.example.domain.repository

import com.example.domain.model.User
import kotlinx.coroutines.flow.StateFlow

sealed interface AuthResult {
    data class Success(val user: User) : AuthResult
    data class Error(val message: String) : AuthResult
}

interface AuthRepository {
    val currentUser: StateFlow<User?>
    val isAuthenticated: StateFlow<Boolean>
    suspend fun login(emailOrUsername: String, password: String): AuthResult
    suspend fun register(fullName: String, email: String, username: String, password: String): AuthResult
    suspend fun forgotPassword(email: String): AuthResult
    suspend fun loginAsGuest()
    suspend fun logout()
}
