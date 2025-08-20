package com.mohsenmashkour.usecasetest

interface UserRepository {
    suspend fun login(username: String, password: String): Result<User>
}