package com.example.projectkotlin.data


interface AuthRepository {
    fun register(name: String, email: String, universityId: String, password: String): AuthResult
    fun login(email: String, password: String): AuthResult
    fun currentUser(): User?
    fun logout()
    fun updateProfile(email: String, newName: String, currentPassword: String, newPassword: String): AuthResult
}