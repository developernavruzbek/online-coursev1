package org.example.payment

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/payments")
class PaymentController(private val service: PaymentService) {

    @PostMapping
    fun create(@RequestBody request: PaymentCreateRequest): PaymentResponse =
        service.createPayment(request)

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): PaymentResponse =
        service.getPayment(id)

    @GetMapping
    fun getAll(): List<PaymentResponse> =
        service.getAllPayments()

    @PostMapping("/{id}/complete")
    fun complete(@PathVariable id: Long): PaymentResponse =
        service.completePayment(id)
}