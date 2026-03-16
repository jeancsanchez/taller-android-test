package com.github.jeancsanchez.testing.presention

import androidx.lifecycle.ViewModel
import com.github.jeancsanchez.testing.data.RepositoryImpl

class LoginViewModel : ViewModel() {

    fun validateLogin(userName: String, password: String): Boolean {
        if (userName.trim().isNotEmpty() && password.trim().isNotEmpty()) {
            return RepositoryImpl.login(userName, password)
        }

        return false
    }
}