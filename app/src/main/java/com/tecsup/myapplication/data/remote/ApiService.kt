package com.tecsup.myapplication.data.remote

import com.tecsup.myapplication.data.model.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}

