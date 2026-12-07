package com.example.projectkotlin.data

data class User(
    val name: String,
    val email: String,
    val universityId: String
)

sealed class AuthResult {
    data class Success(val user: User) : AuthResult()
    data class Error(val message: String) : AuthResult()
}
