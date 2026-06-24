package com.example.laboratorio6_av.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laboratorio6_av.data.model.User
import com.example.laboratorio6_av.data.remote.RetrofitInstance
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    var users by mutableStateOf<List<User>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        getUsers()
    }

    fun getUsers() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                val response = RetrofitInstance.api.getUsers()
                users = response.users ?: emptyList()
            } catch (e: Exception) {
                errorMessage = "Error al obtener las recetas: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }
}