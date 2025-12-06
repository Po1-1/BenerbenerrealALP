package com.hendra.benerbenerrealalp.data.util

import org.json.JSONObject
import retrofit2.Response

// Fungsi ini akan menangkap pesan error asli dari server
suspend fun <T> safeApiCall(call: suspend () -> Response<T>): Result<T> {
    return try {
        val response = call()
        if (response.isSuccessful && response.body() != null) {
            // Ambil body.data jika struktur JSON kamu { data: ... }
            // Karena Generic T di sini adalah WebResponse<UserResponse>, kita return body langsung
            Result.success(response.body()!!)
        } else {
            // PARSING ERROR JSON
            val errorBody = response.errorBody()?.string()
            val errorMessage = try {
                // Coba ambil field "message" dari JSON error
                val jsonObject = JSONObject(errorBody ?: "")
                jsonObject.getString("message")
            } catch (e: Exception) {
                // Jika gagal parsing, gunakan pesan default
                "Terjadi kesalahan: ${response.code()} ${response.message()}"
            }
            Result.failure(Exception(errorMessage))
        }
    } catch (e: Exception) {
        Result.failure(Exception("Gagal terhubung ke server. Cek koneksi internet."))
    }
}