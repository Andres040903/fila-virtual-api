package ec.puce.filavirtual.mapper

import ec.puce.filavirtual.dto.OrderResponse
import ec.puce.filavirtual.entity.OrderEntity

object OrderMapper {
    fun toResponse(e: OrderEntity) = OrderResponse(
        id = e.id,
        customerName = e.customerName,
        status = e.status,
        createdAt = e.createdAt
    )
}
