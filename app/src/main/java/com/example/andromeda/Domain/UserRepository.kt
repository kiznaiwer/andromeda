package com.example.andromeda.Domain

import com.example.andromeda.Data.UserAPI

class UserRepository(private val api: UserAPI) {
    suspend fun getUsers(): Result<List<User>> {
        return try {
            val dtoList = api.getUsers()
            val domainList = dtoList.map { dto ->
                User(
                    id = dto.id,
                    name = dto.name,
                    isChecked = false)
            }
            Result.success(domainList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
