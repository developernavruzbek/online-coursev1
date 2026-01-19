package org.example.user

import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

interface UserService {
    fun create(dto: UserCreateRequest): UserResponse
    fun update(id: Long, dto: UserUpdateRequest): UserResponse
    fun get(id: Long): UserResponse
    fun delete(id: Long)
}
@Service
class UserServiceImpl(
    private val userRepo: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : UserService {

    override fun create(dto: UserCreateRequest): UserResponse {
        if (userRepo.existsByPhoneNumberAndDeletedFalse(dto.phoneNumber))
            throw PhoneNumberAlreadyExistsException()

        val user = User(
            firstName = dto.firstName,
            lastName = dto.lastName,
            phoneNumber = dto.phoneNumber,
            password = passwordEncoder.encode(dto.password),
            role = dto.role
        )

        return userRepo.save(user).toResponse()
    }

    override fun update(id: Long, dto: UserUpdateRequest): UserResponse {
        val user = userRepo.findById(id)
            .orElseThrow { UserNotFoundException() }

        dto.firstName?.let { user.firstName = it }
        dto.lastName?.let { user.lastName = it }
        dto.phoneNumber?.let { user.phoneNumber = it }
        dto.password?.let { user.password = passwordEncoder.encode(it) }
        dto.role?.let { user.role = it }

        return userRepo.save(user).toResponse()
    }

    override fun get(id: Long): UserResponse =
        userRepo.findById(id)
            .orElseThrow { UserNotFoundException() }
            .toResponse()

    override fun delete(id: Long) {
        val user = userRepo.findById(id)
            .orElseThrow { UserNotFoundException() }

        user.deleted = true
        userRepo.save(user)
    }
}

fun User.toResponse() = UserResponse(
    id = id!!,
    firstName = firstName,
    lastName = lastName,
    phoneNumber = phoneNumber,
    role = role
)