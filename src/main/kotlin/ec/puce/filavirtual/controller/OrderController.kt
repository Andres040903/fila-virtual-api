package ec.puce.filavirtual.controller

import ec.puce.filavirtual.dto.*
import ec.puce.filavirtual.service.OrderService
import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/orders")
class OrderController(private val service: OrderService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody @Valid req: CreateOrderRequest): OrderResponse = service.create(req)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): OrderResponse = service.getById(id)

    @GetMapping
    fun list(
        @RequestParam(required = false) status: String?,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): Page<OrderResponse> = service.list(status, page, size)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody @Valid req: UpdateOrderRequest): OrderResponse =
        service.update(id, req)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) = service.delete(id)

    // Relaciones (mínimo 2)
    @PostMapping("/{orderId}/items")
    @ResponseStatus(HttpStatus.CREATED)
    fun addItem(@PathVariable orderId: Long, @RequestBody @Valid req: AddOrderItemRequest): OrderItemResponse =
        service.addItem(orderId, req)

    @GetMapping("/{orderId}/items")
    fun listItems(@PathVariable orderId: Long): List<OrderItemResponse> =
        service.listItems(orderId)
}
