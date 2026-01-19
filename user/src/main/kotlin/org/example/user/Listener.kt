package org.example.user



import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component

@Component
class UserEventListener {

    @EventListener
    fun handleUserCreated(event: UserCreatedEvent) {
        println("User created event received: ${event.phone}")
    }
}

data class UserCreatedEvent(
    val id: Long,
    val phone: String
)