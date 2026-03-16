package com.github.jeancsanchez.testing.data

object RepositoryImpl {

    private val rootUser = "test@gmail.com"
    private val rootPass = "124"


    fun login(userName: String, password: String): Boolean {
        return userName == rootUser && rootPass == password
    }
}