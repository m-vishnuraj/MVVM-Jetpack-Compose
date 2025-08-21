package com.fixware.mvvmdemo.model

import kotlinx.coroutines.delay
import kotlin.random.Random

class UserRepository {

    suspend fun fetchUserData(): NetworkResult<UserData> {
        return try {
            // Simulate network delay
            delay(2000)

            // Simulate potential network failure (20% chance)
            if (Random.nextFloat() < 0.2f) {
                NetworkResult.Error("Network error: Unable to fetch user data")
            } else {
                val userData = UserData(
                    name = "John Doe",
                    age = 30
                )
                NetworkResult.Success(userData)
            }
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Unknown error occurred")
        }
    }
}