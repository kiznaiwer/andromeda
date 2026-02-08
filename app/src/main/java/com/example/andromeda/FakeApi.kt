package com.example.andromeda

import kotlinx.coroutines.delay

class FakeApi(val api: Data){
    suspend fun getUsers() : List<User>{
        delay(2000)

        val success = (0..1).random() == 1

        if (success){
            return api.users
        } else {
            throw RuntimeException("Network error")
        }
    }
}