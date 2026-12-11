package com.kpmg.test.data.remote

import com.kpmg.test.data.model.CustomerDto
import retrofit2.http.GET

interface CustomerApi {

    @GET("users")
    suspend fun getUsers(): List<CustomerDto>
}