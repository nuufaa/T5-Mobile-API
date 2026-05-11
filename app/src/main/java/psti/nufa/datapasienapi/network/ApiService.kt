package psti.nufa.datapasienapi.network

import psti.nufa.datapasienapi.model.ApiResponse
import psti.nufa.datapasienapi.model.LoginRequest
import psti.nufa.datapasienapi.model.LoginResponse
import psti.nufa.datapasienapi.model.Pasien
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {

    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @GET("pasien")
    suspend fun getPasien(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Pasien>>>
}