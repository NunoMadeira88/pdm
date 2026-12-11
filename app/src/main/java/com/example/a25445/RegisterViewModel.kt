package com.example.a25445

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class RegisterResult {
    IDLE,               // nada aconteceu ainda
    INVALID_EMAIL,      // isEmailValid() falhou
    INVALID_USERNAME,   // isUsernameValid() falhou
    INVALID_PASSWORD,   // isPasswordValid() falhou
    PASSWORD_MISMATCH,  // isPasswordConfirmed() falhou
    SUCCESS             // passou tudo
}

class RegisterViewModel : ViewModel(){
    private val _state = MutableStateFlow(RegisterResult.IDLE)
    val state: StateFlow<RegisterResult> = _state.asStateFlow()

    fun register( email : String,username : String ,password:String,password_confirmation:String){
        val validator = RegisterValidator(email,username,password,password_confirmation)

        if (!validator.isEmailValid()) {
            _state.value = RegisterResult.INVALID_EMAIL
        } else if (!validator.isUsernameValid()) {
            _state.value = RegisterResult.INVALID_USERNAME
        } else if (!validator.isPasswordValid()) {
            _state.value = RegisterResult.INVALID_PASSWORD
        } else if (!validator.isPasswordConfirmed()) {
            _state.value = RegisterResult.PASSWORD_MISMATCH
        }else {
            _state.value = RegisterResult.SUCCESS
        }
    }

    fun resetState() {
        _state.value = RegisterResult.IDLE
    }
}
