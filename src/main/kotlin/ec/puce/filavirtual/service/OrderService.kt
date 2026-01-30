package ec.puce.filavirtual.service

import ec.puce.filavirtual.dto.*
import ec.puce.filavirtual.entity.OrderEntity
import ec.puce.filavirtual.entity.OrderItemEntity
import ec.puce.filavirtual.exception.BadRequestException
import ec.puce.filavirtual.exception.NotFoundException
import ec.puce.filavirtual.mapper.OrderMapper
import ec.puce.filavirtual.mapper.ProductMapper
import ec.puce.filavirtual.repository.OrderItemRepository
import ec.puce.filavirtual.repository.OrderRepository
import ec.puce.filavirtual.repository.ProductRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service

@Service
class OrderService(
    private val orderRepo: OrderRepository,
    private val productRepo: ProductRepository,
    private val itemRepo: OrderItemRepository
) {

    fun create(req: CreateOrderRequest): OrderResponse {
        val saved = orderRepo.save(OrderEntity(customerName = req.customerName))
        return OrderMapper.toResponse(saved)
    }

    fun getById(id: Long): OrderResponse {
        val order = orderRepo.findById(id).orElseThrow { NotFoundException("Order not found") }
        return OrderMapper.toResponse(order)
    }

    fun list(status: String?, page: Int, size: Int): Page<OrderResponse> {
        if (page < 0 || size <= 0) throw BadRequestException("Invalid page/size")
        val pageable = PageRequest.of(page, size)
        val result = if (status.isNullOrBlank()) orderRepo.findAll(pageable) else orderRepo.findByStatus(status, pageable)
        return result.map(OrderMapper::toResponse)
    }

    fun update(id: Long, req: UpdateOrderRequest): OrderResponse {
        val order = orderRepo.findById(id).orElseThrow { NotFoundException("Order not found") }
        val updated = orderRepo.save(order.copy(customerName = req.customerName, status = req.status))
        return OrderMapper.toResponse(updated)
    }

    fun delete(id: Long) {
        if (!orderRepo.existsById(id)) throw NotFoundException("Order not found")
        orderRepo.deleteById(id)
    }

    // Relaciones: crear hijo dentro de padre
    fun addItem(orderId: Long, req: AddOrderItemRequest): OrderItemResponse {
        val order = orderRepo.findById(orderId).orElseThrow { NotFoundException("Order not found") }
        val product = productRepo.findById(req.productId).orElseThrow { NotFoundException("Product not found") }

        val saved = itemRepo.save(OrderItemEntity(order = order, product = product, quantity = req.quantity))

        return OrderItemResponse(
            id = saved.id,
            product = ProductMapper.toResponse(product),
            quantity = saved.quantity
        )
    }

    // Relaciones: listar hijos por padre
    fun listItems(orderId: Long): List<OrderItemResponse> {
        if (!orderRepo.existsById(orderId)) throw NotFoundException("Order not found")
        return itemRepo.findAllByOrderId(orderId).map {
            OrderItemResponse(
                id = it.id,
                product = ProductMapper.toResponse(it.product),
                quantity = it.quantity
            )
        }
    }
}
