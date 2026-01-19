package org.example.payment

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

@FeignClient(name = "user-service", url = "http://localhost:8084")
interface UserClient {
    @GetMapping("/api/v1/users/{id}")
    fun getUserById(@PathVariable id: Long): UserResponse
}

@FeignClient(name = "course-service", url = "http://localhost:8085")
interface CourseClient {
    @GetMapping("/api/v1/courses/{id}")
    fun getCourseById(@PathVariable id: Long): CourseResponse
}
