package com.example.a25445

class RegisterValidator(
    val email: String,
    val username: String,
    val password: String,
    val passwordConfirmation: String
) {

    fun isEmailValid(): Boolean {
        var check = false
        val emailLength = email.length

        if (emailLength > 20 && email.contains("@")) {
            check = true
        }

        return check
    }

    fun isUsernameValid(): Boolean {
        var check = false
        val usernameLength = username.length

        if (usernameLength > 10 && !username.contains(" ")) {
            check = true
        }

        return check
    }

    fun isPasswordValid(): Boolean {
        var check = false
        val passwordLength = password.length

        if (passwordLength > 20&& !password.contains(" ") && password.any { it.isUpperCase() } && password.any { it.isDigit() }) {
            check = true
        }

        return check
    }

    fun isPasswordConfirmed(password: String, passwordConfirmation: String): Boolean {
        var check = false

        if (password == passwordConfirmation) {
            check = true
        }

        return check
    }
}