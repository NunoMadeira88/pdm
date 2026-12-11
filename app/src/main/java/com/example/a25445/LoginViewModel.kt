package com.example.a25445

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class LoginResult{
    IDLE,
    INVALID_USERNAME,
    SAME_AS_USERNAME,
    INVALID_PASSWORD,
    SUCCESS
}

class LoginViewModel: ViewModel() {
    private val _state = MutableStateFlow(LoginResult.IDLE)
    val state: StateFlow<LoginResult> = _state.asStateFlow()

    fun login(username: String, password: String) {
        val validator = GetLogin(username, password)

        if (!validator.logs()) {
            _state.value = LoginResult.INVALID_USERNAME
        } else if (validator.isSameAsPassword()) {
            _state.value = LoginResult.SAME_AS_USERNAME
        } else if (!validator.checkPassword()) {
            _state.value = LoginResult.INVALID_PASSWORD
        } else {
            _state.value = LoginResult.SUCCESS
        }
    }

    fun resetState() {
        _state.value = LoginResult.IDLE
    }
}
