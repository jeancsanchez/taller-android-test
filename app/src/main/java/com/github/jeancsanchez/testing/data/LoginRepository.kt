package com.github.jeancsanchez.testing.data

interface LoginRepository {

    fun login(userName: String, password: String): Boolean
}