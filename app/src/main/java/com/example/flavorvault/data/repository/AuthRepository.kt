package com.example.flavorvault.data.repository

import com.example.flavorvault.data.remote.SupabaseManager
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email

class AuthRepository {
    private val auth = SupabaseManager.client.auth

    // NEW: Helper to check if session exists
    fun isUserLoggedIn(): Boolean = auth.currentSessionOrNull() != null

    suspend fun signUp(email: String, password: String) {
        auth.signUpWith(Email) {
            this.email = email
            this.password = password
        }
    }

    suspend fun signIn(email: String, password: String) {
        auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
    }

    fun getCurrentUser() = auth.currentUserOrNull()

    suspend fun signOut() = auth.signOut()
}