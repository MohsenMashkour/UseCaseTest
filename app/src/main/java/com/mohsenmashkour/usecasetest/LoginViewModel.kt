package com.mohsenmashkour.usecasetest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val loginUseCase: LoginUseCase) : ViewModel() {
    private val _state = MutableStateFlow("")
    val state = _state.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val result = loginUseCase(username, password)
            result.onSuccess {
                _state.value = "Welcome ${it.name}"
            }.onFailure {
                _state.value = it.message ?: "Unknown error"
            }

        }
    }
}