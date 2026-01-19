package org.example.course

data class CourseCreateDto(
    val title: String,
    val description: String,
    val price: Double,
    val authorId: Long
)

data class CourseResponseDto(
    val id: Long,
    val title: String,
    val description: String,
    val price: Double
) {
    companion object {
        fun fromEntity(entity: Course) = CourseResponseDto(
            entity.id!!, entity.title, entity.description, entity.price
        )
    }
}

data class BaseMessage(val code: Int? = null, val message: String? = null) {
    companion object {
        var OK = BaseMessage(0, "OK")
    }
}