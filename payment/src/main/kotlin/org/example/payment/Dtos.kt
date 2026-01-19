package org.example.payment

import java.math.BigDecimal

data class PaymentCreateRequest(
    val userId: Long,
    val courseId: Long,
    val amount: BigDecimal
)

data class PaymentResponse(
    val id: Long,
    val userId: Long,
    val courseId: Long,
    val amount: BigDecimal,
    val status: PaymentStatus,
    val paidAt: String?,
    val user: UserResponse?,       // Feign orqali olingan user
    val course: CourseResponse?    // Feign orqali olingan course
)

data class UserResponse(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val role: String
)

data class CourseResponse(
    val id: Long,
    val title: String,
    val description: String,
    val price: Double,
    val authorId: Long
)