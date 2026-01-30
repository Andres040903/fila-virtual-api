package ec.puce.filavirtual.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.Instant

data class CreateOrderRequest(
    @field:NotBlank val customerName: String
)

data class UpdateOrderRequest(
    @field:NotBlank val customerName: String,
    @field:NotBlank val status: String
)

data class OrderResponse(
    val id: Long,
    val customerName: String,
    val status: String,
    val createdAt: Instant
)

data class AddOrderItemRequest(
    @field:NotNull val productId: Long,
    @field:Min(1) val quantity: Int
)

data class OrderItemResponse(
    val id: Long,
    val product: ProductResponse,
    val quantity: Int
)
