package com.example.inprideexchange.Tutor.modal

import kotlinx.coroutines.delay

class UserRepository {

    suspend fun fetchUserData(): UserData{
        delay(2000)
        return UserData("Powell", 29)
    }

    // New function for list of users
    suspend fun fetchUserList(): List<UserData> {
        delay(2000) // simulate network delay
        return listOf(
            UserData("Powell", 29),
            UserData("Alice", 25),
            UserData("Bob", 32),
            UserData("Charlie", 28),
            UserData("David", 35)
        )
    }
}