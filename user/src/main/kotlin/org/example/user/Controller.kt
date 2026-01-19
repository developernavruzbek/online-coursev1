package org.example.user

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/users")
class UserController(
    private val service: UserService
) {

    @PostMapping
    fun create(@RequestBody dto: UserCreateRequest): ResponseEntity<UserResponse> =
        ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto))

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long) = ResponseEntity.ok(service.get(id))

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody dto: UserUpdateRequest) =
        ResponseEntity.ok(service.update(id, dto))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Unit> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }
}
