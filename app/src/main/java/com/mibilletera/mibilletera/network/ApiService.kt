package com.mibilletera.mibilletera.network


import com.mibilletera.mibilletera.models.AuthResponse
import com.mibilletera.mibilletera.models.LoginRequest
import com.mibilletera.mibilletera.models.RegisterResponse
import com.mibilletera.mibilletera.models.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface ApiService {


    @POST("api/auth/login")

    suspend fun login(@Body loginRequest: LoginRequest): Response<AuthResponse>


    @POST("api/auth/register")
    suspend fun register(@Body user: User): Response<RegisterResponse>
}
