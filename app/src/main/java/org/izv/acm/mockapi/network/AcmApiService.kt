package org.izv.acm.mockapi.network

import org.izv.acm.mockapi.model.User
import retrofit2.http.GET

interface AcmApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}