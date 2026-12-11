package com.example.a25445

class RegisterValidator(
    val email: String,
    val username: String,
    val password: String,
    val passwordConfirmation: String
) {
    fun isEmailValid(): Boolean {
        var check = false
        if (email.length > 20 && email.contains("@")) {
            check = true
        }
        return check
    }
    fun isUsernameValid(): Boolean {
        var check = false
        if (username.length > 10 && !username.contains(" ")) {
            check = true
        }
        return check
    }
    fun isPasswordValid(): Boolean {
        var check = false
        if (password.length > 20&& !password.contains(" ") && password.any { it.isUpperCase() } && password.any { it.isDigit() }) {
            check = true
        }
        return check
    }
    fun isPasswordConfirmed(): Boolean {
        var check = false
        if (password == passwordConfirmation) {
            check = true
        }
        return check
    }
}