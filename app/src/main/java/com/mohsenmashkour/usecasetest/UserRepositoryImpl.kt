package com.mohsenmashkour.usecasetest

class UserRepositoryImpl: UserRepository {
    override suspend fun login(
        username: String,
        password: String
    ): Result<User> {
        return if (username == "admin" && password == "Admin1") {
            Result.success(User(1, "Admin"))
        } else {
            Result.failure(Exception("Invalid username or password"))

        }
    }
}