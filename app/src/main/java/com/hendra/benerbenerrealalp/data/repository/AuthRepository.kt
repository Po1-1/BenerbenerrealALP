package com.hendra.benerbenerrealalp.data.repository

import com.hendra.benerbenerrealalp.data.dto.WebResponse
import com.hendra.benerbenerrealalp.data.service.ApiService
import com.hendra.benerbenerrealalp.data.util.safeApiCall
import com.hendra.benerbenerrealalp.ui.model.LoginRequest
import com.hendra.benerbenerrealalp.ui.model.RegisterRequest
import com.hendra.benerbenerrealalp.ui.model.UserResponse

class AuthRepository(private val api: ApiService) {

    suspend fun register(req: RegisterRequest): Result<UserResponse> {
        // Panggil API
        val result = safeApiCall { api.register(req) }

        // Mapping dari WebResponse<UserResponse> ke UserResponse
        // Kita ubah 'it' menjadi variable bernama 'response' agar jelas
        return result.map { response ->
            response.data
        }
    }

    suspend fun login(req: LoginRequest): Result<UserResponse> {
        val result = safeApiCall { api.login(req) }

        return result.map { response ->
            response.data
        }
    }
}