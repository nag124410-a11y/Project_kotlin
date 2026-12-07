package com.example.projectkotlin.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectkotlin.data.AppPreferences
import com.example.projectkotlin.data.AuthRepository
import com.example.projectkotlin.data.AuthResult
import com.example.projectkotlin.data.LocalAuthRepository
import com.example.projectkotlin.data.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AuthRepository = LocalAuthRepository(application)
    private val prefs = AppPreferences(application)

    var currentUser by mutableStateOf(repository.currentUser())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    // ---------- Onboarding ----------

    val onboardingSeen: Boolean get() = prefs.onboardingSeen

    fun markOnboardingSeen() {
        prefs.onboardingSeen = true
    }

    // ---------- Auth ----------

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        runAuth(
            action = { repository.login(email, password) },
            onSuccess = { user ->
                currentUser = user
                onSuccess()
            }
        )
    }


    fun register(
        name: String,
        email: String,
        universityId: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        runAuth(
            action = { repository.register(name, email, universityId, password) },
            onSuccess = { onSuccess() }
        )
    }

    fun updateProfile(
        newName: String,
        currentPassword: String,
        newPassword: String,
        onSuccess: () -> Unit
    ) {
        val user = currentUser ?: return
        runAuth(
            action = { repository.updateProfile(user.email, newName, currentPassword, newPassword) },
            onSuccess = { updated ->
                currentUser = updated
                onSuccess()
            }
        )
    }

    fun logout() {
        repository.logout()
        currentUser = null
        errorMessage = null
    }

    fun clearError() {
        errorMessage = null
    }

    // ---------- internal ----------

    private fun runAuth(action: () -> AuthResult, onSuccess: (User) -> Unit) {
        if (isLoading) return
        isLoading = true
        errorMessage = null

        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) { action() }
            isLoading = false
            when (result) {
                is AuthResult.Success -> onSuccess(result.user)
                is AuthResult.Error -> errorMessage = result.message
            }
        }
    }
}
