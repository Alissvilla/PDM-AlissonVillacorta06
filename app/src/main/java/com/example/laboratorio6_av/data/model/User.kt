package com.example.laboratorio6_av.data.model

import com.google.gson.annotations.SerializedName

data class UserResponse(
    @SerializedName("meals")
    val users: List<User>?
)

data class User(
    @SerializedName("idMeal")
    val id: String,

    @SerializedName("strMeal")
    val name: String,

    @SerializedName("strCategory")
    val category: String?,

    @SerializedName("strArea")
    val country: String?,

    @SerializedName("strMealThumb")
    val imageUrl: String?
)