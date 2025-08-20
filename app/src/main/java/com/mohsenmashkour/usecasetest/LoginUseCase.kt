package com.mohsenmashkour.usecasetest

class LoginUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(username: String, password: String): Result<User> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(Exception("Fields cannot be empty"))
        }
        // Check if password contains both letters and numbers
        val hasLetter = password.any { it.isLetter() }
        val hasDigit = password.any { it.isDigit() }
        val hasUpperCase = password.any { it.isUpperCase() }
        val hasLowerCase = password.any { it.isLowerCase() }
        if (!hasLetter || !hasDigit || !hasUpperCase || !hasLowerCase) {
            return Result.failure(Exception("Password must contain at least one uppercase letter, one lowercase letter, and one digit"))
        }
        return repository.login(username, password)
    }
}