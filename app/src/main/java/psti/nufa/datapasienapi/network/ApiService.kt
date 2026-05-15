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
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.DELETE

interface ApiService {

    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @GET("pasien")
    suspend fun getPasien(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Pasien>>>

    @POST("pasien")
    suspend fun createPasien(
        @Header("Authorization") token: String,
        @Body pasien: Pasien
    ): Response<ApiResponse<Pasien>>

    @PUT("pasien/{id}")
    suspend fun updatePasien(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body pasien: Pasien
    ): Response<ApiResponse<Pasien>>

    @DELETE("pasien/{id}")
    suspend fun deletePasien(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Pasien>>
}