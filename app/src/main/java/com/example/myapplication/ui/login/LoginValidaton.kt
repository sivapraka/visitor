package com.example.myapplication.ui.login

data class LoginValidation(
    val usernameError: String? = null,
    val passwordError: String? = null
) {
    fun isValid() = usernameError == null && passwordError == null
}