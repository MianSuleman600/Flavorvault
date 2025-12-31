package com.example.flavorvault.ui.screens.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flavorvault.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Industry Standard: Data class for UI State
data class AuthUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isLoginMode: Boolean = true
)

class AuthViewModel(private val repository: AuthRepository = AuthRepository()) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun toggleMode() {
        _uiState.update { it.copy(isLoginMode = !it.isLoginMode, errorMessage = null) }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun handleAuth(email: String, pass: String, onSuccess: () -> Unit) {
        Log.d("AuthViewModel", "handleAuth called - isLoginMode: ${_uiState.value.isLoginMode}")
        Log.d("AuthViewModel", "Email: $email")

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.update { it.copy(errorMessage = "Please enter a valid email address") }
            Log.e("AuthViewModel", "Invalid email format")
            return
        }
        if (pass.length < 6) {
            _uiState.update { it.copy(errorMessage = "Password must be at least 6 characters") }
            Log.e("AuthViewModel", "Password too short")
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                if (_uiState.value.isLoginMode) {
                    Log.d("AuthViewModel", "Attempting sign in...")
                    repository.signIn(email, pass)
                    Log.d("AuthViewModel", "Sign in successful!")
                } else {
                    Log.d("AuthViewModel", "Attempting sign up...")
                    repository.signUp(email, pass)
                    Log.d("AuthViewModel", "Sign up successful!")
                }
                onSuccess()
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Auth failed: ${e.message}", e)
                Log.e("AuthViewModel", "Exception type: ${e.javaClass.simpleName}")
                _uiState.update {
                    it.copy(errorMessage = "Error: ${e.message ?: "Authentication failed"}")
                }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}