package com.example.a25445

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a25445.data.AppDatabase
import com.example.a25445.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class RegisterResult {
    IDLE,               // nada aconteceu ainda
    INVALID_EMAIL,      // isEmailValid() falhou
    INVALID_USERNAME,   // isUsernameValid() falhou
    INVALID_PASSWORD,   // isPasswordValid() falhou
    PASSWORD_MISMATCH,
    USERNAME_TAKEN,// isPasswordConfirmed() falhou
    SUCCESS,
EMAIL_TAKEN,// passou tudo
}

class RegisterViewModel(application: Application) : AndroidViewModel(application){
    private val repository = UserRepository(AppDatabase(application).userDAO())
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
            viewModelScope.launch {

                if ( repository.emailExists(email)){

                    _state.value = RegisterResult.EMAIL_TAKEN
                }else{
                val created = repository.addUser(email, username, password)
                if (created) {
                    _state.value = RegisterResult.SUCCESS
                } else {
                    _state.value = RegisterResult.USERNAME_TAKEN
                }
        }
    }
    }

    }
    fun resetState() {
        _state.value = RegisterResult.IDLE
    }
}


