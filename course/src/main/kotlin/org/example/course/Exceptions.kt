package org.example.course


import org.springframework.context.MessageSource
import org.springframework.context.i18n.LocaleContextHolder
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authorization.AuthorizationDeniedException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler(
    private val messageSource: MessageSource,
) {
    @ExceptionHandler(Exception::class) // Throwable o'rniga Exception ishlatish tavsiya etiladi
    fun handleExceptions(exception: Exception): ResponseEntity<Any> {
        return when (exception) {
            // 1. O'zimiz yaratgan Custom xatolar uchun
            is MyException -> {
                ResponseEntity
                    .badRequest()
                    .body(exception.getErrorMessage(messageSource))
            }

            // 2. Ruxsat berilmagan holatlar uchun
            is AccessDeniedException, is AuthorizationDeniedException -> {
                ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body(BaseMessage(403, "Sizda ushbu amalni bajarish uchun ruxsat yo'q!"))
            }

            // 3. Bazadagi Unique Constraint xatolari uchun (Email yoki Username dublikat bo'lsa)
            is DataIntegrityViolationException -> {
                ResponseEntity
                    .badRequest()
                    .body(BaseMessage(103, "Ma'lumotlar bazasida ziddiyat: bu ma'lumot allaqachon mavjud."))
            }

            // 4. Validation xatolari uchun (@Valid ishlatilganda)
            is MethodArgumentNotValidException -> {
                val errors = exception.bindingResult?.fieldErrors?.joinToString(", ") { "${it.field}: ${it.defaultMessage}" }
                ResponseEntity
                    .badRequest()
                    .body(BaseMessage(400, "Validatsiya xatosi: $errors"))
            }

            // 5. Qolgan barcha kutilmagan xatolar uchun
            else -> {
                exception.printStackTrace() // Logda xatoni ko'rish uchun
                ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(BaseMessage(100, "Iltimos support bilan bog'laning. Xatolik: ${exception.message}"))
            }
        }
    }
}



sealed class MyException(message: String? = null) : RuntimeException(message) {
    abstract fun errorType(): ErrorCode
    protected open fun getErrorMessageArguments(): Array<Any?>? = null

    fun getErrorMessage(errorMessageSource: MessageSource): BaseMessage {
        val message = try {
            errorMessageSource.getMessage(
                errorType().toString(),
                getErrorMessageArguments(),
                LocaleContextHolder.getLocale()
            )
        } catch (e: Exception) {

            errorType().toString().replace("_", " ")
        }

        return BaseMessage(errorType().code, message)
    }
}

class CourseNotFoundException : MyException() {
    override fun errorType() = ErrorCode.COURSE_NOT_FOUND
}