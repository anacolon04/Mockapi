package org.izv.acm.mockapi.data

import org.izv.acm.mockapi.model.User
import org.izv.acm.mockapi.network.AcmApiService

interface UsersRepository {
    suspend fun getUsers(): List<User>
}

class NetworkUsersRepository(
    private val acmApiService: AcmApiService
) : UsersRepository {
    override suspend fun getUsers(): List<User> = acmApiService.getUsers()
}