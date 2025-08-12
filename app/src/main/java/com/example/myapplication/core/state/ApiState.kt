package com.example.myapplication.core.state

sealed interface ApiState {
    data object Loading : ApiState
    data class Error(val msg: String) : ApiState
    data object Success : ApiState
}