package org.example.user



data class UserCreateRequest(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val password: String,
    val role: Role = Role.STUDENT
)

data class UserUpdateRequest(
    val firstName: String? = null,
    val lastName: String? = null,
    val phoneNumber: String? = null,
    val password: String? = null,
    val role: Role? = null
)

data class UserResponse(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val role: Role
)
