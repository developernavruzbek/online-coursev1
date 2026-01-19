package org.example.course

import org.springframework.stereotype.Service

interface CourseService {
    fun create(dto: CourseCreateDto): CourseResponseDto
    fun getAll(): List<CourseResponseDto>
    fun getById(id: Long): CourseResponseDto
}

@Service
class CourseServiceImpl(private val repository: CourseRepository) : CourseService {
    override fun create(dto: CourseCreateDto): CourseResponseDto {
        val course = Course(dto.title, dto.description, dto.price, dto.authorId)
        return CourseResponseDto.fromEntity(repository.save(course))
    }

    override fun getAll() = repository.findAllNotDeleted().map { CourseResponseDto.fromEntity(it) }

    override fun getById(id: Long) = repository.findByIdAndDeletedFalse(id)
        ?.let { CourseResponseDto.fromEntity(it) }
        ?: throw CourseNotFoundException() // Keyin buni ham CustomException qilsa bo'ladi
}