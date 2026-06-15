package org.izv.acm.mockapi.data


import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.izv.acm.mockapi.network.AcmApiService

interface AppContainer {
    val usersRepository: UsersRepository
}

class DefaultAppContainer : AppContainer {

    private val baseUrl = "https://6942aae769b12460f3124d59.mockapi.io/api/acm/"

    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    private val acmService: AcmApiService by lazy {
        retrofit.create(AcmApiService::class.java)
    }

    override val usersRepository: UsersRepository by lazy {
        NetworkUsersRepository(acmService)
    }
}