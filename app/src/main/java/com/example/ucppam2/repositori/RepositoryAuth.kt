package com.example.ucppam2.repositori

import com.example.ucppam2.apiservice.ServiceApiKatalog
import com.example.ucppam2.modeldata.LoginRequest
import com.example.ucppam2.modeldata.LoginResponse
import retrofit2.Response

class RepositoryAuth(
    private val serviceApi: ServiceApiKatalog,
    private val tokenManager: TokenManager
) {
    suspend fun login(username: String, password: String): Response<LoginResponse> {
        val res = serviceApi.login(LoginRequest(username, password))
        res.body()?.token?.let { tokenManager.saveToken(it) }
        return res
    }

    fun logout() = tokenManager.clear()
}