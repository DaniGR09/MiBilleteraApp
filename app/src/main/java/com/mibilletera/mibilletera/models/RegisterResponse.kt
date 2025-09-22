package com.mibilletera.mibilletera.models

import com.google.gson.annotations.SerializedName

data class RegisterResponse(
    @SerializedName("message")
    val message: String? = null,

    @SerializedName("user")
    val user: User? = null,

    @SerializedName("token")
    val token: String? = null
) {
    fun isSuccess(): Boolean {
        return message?.contains("exitoso", ignoreCase = true) == true ||
                message?.contains("success", ignoreCase = true) == true ||
                message?.contains("registrado", ignoreCase = true) == true ||
                (user != null && token != null)
    }
}