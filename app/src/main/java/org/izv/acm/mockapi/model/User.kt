package org.izv.acm.mockapi.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val name: String,
    @SerialName(value = "avatar")
    val avatarUrl: String
)