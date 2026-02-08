package com.example.andromeda

class Repository (private val api: FakeApi){
    suspend fun getData() : Result<List<User>>{

        return try{
            Result.success(api.getUsers())
        } catch (message: Exception){
            Result.failure(message)
        }
    }
}