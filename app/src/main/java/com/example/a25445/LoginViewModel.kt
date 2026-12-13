package com.example.a25445

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a25445.data.AppDatabase
import com.example.a25445.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class LoginResult{
    IDLE,
    INVALID_USERNAME,
    SAME_AS_USERNAME,
    INVALID_PASSWORD,
    WRONG_CREDENTIALS,
    SUCCESS
}

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val _state = MutableStateFlow(LoginResult.IDLE)
    private val repository = UserRepository(AppDatabase(application).userDAO())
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
            viewModelScope.launch{
                if (repository.loginCheck(username,password)){


                    _state.value = LoginResult.SUCCESS

                }else{

                    _state.value = LoginResult.WRONG_CREDENTIALS
                }





            }
        }





    }

    fun resetState() {
        _state.value = LoginResult.IDLE
    }
}
