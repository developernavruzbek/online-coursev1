package org.example.payment

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.Date

interface PaymentService {
    fun createPayment(request: PaymentCreateRequest): PaymentResponse
    fun getPayment(id: Long): PaymentResponse
    fun getAllPayments(): List<PaymentResponse>
    fun completePayment(id: Long): PaymentResponse
}

@Service
class PaymentServiceImpl(
    private val repository: PaymentRepository,
    private val userClient: UserClient,
    private val courseClient: CourseClient
) : PaymentService {

    @Transactional
    override fun createPayment(request: PaymentCreateRequest): PaymentResponse {

        val user = userClient.getUserById(request.userId)
        val course = courseClient.getCourseById(request.courseId)
        val existingPayment = repository.findByUserIdAndCourseId(request.userId, request.courseId)
        if (existingPayment != null) {
            throw RuntimeException("User has already paid for this course")
        }
        val payment = Payment(
            userId = user.id,
            courseId = course.id,
            amount = request.amount,
            status = PaymentStatus.PENDING
        )

        val saved = repository.save(payment)
        return saved.toDto(user, course)
    }

    override fun getPayment(id: Long): PaymentResponse {
        val payment = repository.findById(id).orElseThrow { RuntimeException("Payment not found") }
        val user = userClient.getUserById(payment.userId)
        val course = courseClient.getCourseById(payment.courseId)
        return payment.toDto(user, course)
    }

    override fun getAllPayments(): List<PaymentResponse> =
        repository.findAll().map {
            val user = userClient.getUserById(it.userId)
            val course = courseClient.getCourseById(it.courseId)
            it.toDto(user, course)
        }

    @Transactional
    override fun completePayment(id: Long): PaymentResponse {
        val payment = repository.findById(id).orElseThrow { RuntimeException("Payment not found") }
        payment.status = PaymentStatus.COMPLETED
        payment.paidAt = Date()
        val saved = repository.save(payment)
        val user = userClient.getUserById(saved.userId)
        val course = courseClient.getCourseById(saved.courseId)
        return saved.toDto(user, course)
    }

    private fun Payment.toDto(user: UserResponse, course: CourseResponse) = PaymentResponse(
        id = this.id!!,
        userId = this.userId,
        courseId = this.courseId,
        amount = this.amount,
        status = this.status,
        paidAt = this.paidAt?.toString(),
        user = user,
        course = course
    )
}