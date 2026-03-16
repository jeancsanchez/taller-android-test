package com.github.jeancsanchez.testing.presention

sealed class LoginEvent {

    data class OnLoginEvent(
        val userName: String,
        val password: String
    ) : LoginEvent()
}