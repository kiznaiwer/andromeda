package com.example.andromeda.Data

import retrofit2.http.GET

interface UserAPI {

    @GET("users")
    suspend fun getUsers(): List<UserDTO>
}