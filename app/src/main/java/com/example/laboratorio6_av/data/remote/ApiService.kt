package com.example.laboratorio6_av.data.remote

import com.example.laboratorio6_av.data.model.UserResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("search.php")
    suspend fun getUsers(
        @Query("s") search: String = ""
    ): UserResponse
}