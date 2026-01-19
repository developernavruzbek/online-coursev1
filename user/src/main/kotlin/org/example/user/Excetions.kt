package org.example.user

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

data class BaseMessage(
    val code: Int,
    val message: String
)

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException::class)
    fun userNotFound(): ResponseEntity<BaseMessage> =
        ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(BaseMessage(104, "User not found"))

    @ExceptionHandler(PhoneNumberAlreadyExistsException::class)
    fun phoneExists(): ResponseEntity<BaseMessage> =
        ResponseEntity.badRequest()
            .body(BaseMessage(202, "Phone number already exists"))
}

class UserNotFoundException : RuntimeException()
class PhoneNumberAlreadyExistsException : RuntimeException()