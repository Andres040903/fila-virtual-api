package ec.puce.filavirtual.service

import ec.puce.filavirtual.dto.*
import ec.puce.filavirtual.entity.OrderEntity
import ec.puce.filavirtual.entity.OrderItemEntity
import ec.puce.filavirtual.entity.ProductEntity
import ec.puce.filavirtual.exception.BadRequestException
import ec.puce.filavirtual.exception.NotFoundException
import ec.puce.filavirtual.repository.OrderItemRepository
import ec.puce.filavirtual.repository.OrderRepository
import ec.puce.filavirtual.repository.ProductRepository
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.mockito.kotlin.*
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest
import java.math.BigDecimal
import java.util.*

class OrderServiceTest {

    private val orderRepo = mock<OrderRepository>()
    private val productRepo = mock<ProductRepository>()
    private val itemRepo = mock<OrderItemRepository>()
    private val service = OrderService(orderRepo, productRepo, itemRepo)

    @Test
    fun `create saves order`() {
        val captor = argumentCaptor<OrderEntity>()
        whenever(orderRepo.save(captor.capture())).thenAnswer {
            captor.firstValue.copy(id = 1)
        }

        val res = service.create(CreateOrderRequest("Andres"))
        assertEquals(1, res.id)
        assertEquals("Andres", res.customerName)
        verify(orderRepo).save(any())
    }

    @Test
    fun `getById throws when not found`() {
        whenever(orderRepo.findById(1)).thenReturn(Optional.empty())
        assertThrows(NotFoundException::class.java) { service.getById(1) }
    }

    @Test
    fun `getById returns order when found`() {
        whenever(orderRepo.findById(1)).thenReturn(Optional.of(OrderEntity(1, "Andres", "CREATED")))

        val res = service.getById(1)

        assertEquals(1, res.id)
        assertEquals("Andres", res.customerName)
        assertEquals("CREATED", res.status)
        verify(orderRepo).findById(1)
    }

    @Test
    fun `list throws on invalid page`() {
        assertThrows(BadRequestException::class.java) { service.list(null, -1, 10) }
        assertThrows(BadRequestException::class.java) { service.list(null, 0, 0) }
    }

    @Test
    fun `list returns page when no status`() {
        val page = PageImpl(listOf(OrderEntity(1, "A", "CREATED")), PageRequest.of(0, 10), 1)
        whenever(orderRepo.findAll(any<PageRequest>())).thenReturn(page)

        val res = service.list(null, 0, 10)
        assertEquals(1, res.totalElements)
        verify(orderRepo).findAll(any<PageRequest>())
    }

    @Test
    fun `list returns page filtered by status`() {
        val page = PageImpl(listOf(OrderEntity(1, "A", "CREATED")), PageRequest.of(0, 10), 1)
        whenever(orderRepo.findByStatus(eq("CREATED"), any())).thenReturn(page)

        val res = service.list("CREATED", 0, 10)
        assertEquals(1, res.totalElements)
        verify(orderRepo).findByStatus(eq("CREATED"), any())
    }


    @Test
    fun `list treats blank status as no filter`() {
        val page = PageImpl(listOf(OrderEntity(1, "A", "CREATED")), PageRequest.of(0, 10), 1)
        whenever(orderRepo.findAll(any<PageRequest>())).thenReturn(page)

        val res = service.list("   ", 0, 10)

        assertEquals(1, res.totalElements)
        verify(orderRepo).findAll(any<PageRequest>())
        verify(orderRepo, never()).findByStatus(any(), any())
    }

    @Test
    fun `update throws when not found`() {
        whenever(orderRepo.findById(1)).thenReturn(Optional.empty())
        assertThrows(NotFoundException::class.java) {
            service.update(1, UpdateOrderRequest("X", "CREATED"))
        }
    }

    @Test
    fun `update saves changes`() {
        whenever(orderRepo.findById(1)).thenReturn(Optional.of(OrderEntity(1, "A", "CREATED")))

        val captor = argumentCaptor<OrderEntity>()
        whenever(orderRepo.save(captor.capture())).thenAnswer {
            captor.firstValue
        }

        val res = service.update(1, UpdateOrderRequest("B", "DONE"))
        assertEquals("B", res.customerName)
        assertEquals("DONE", res.status)
        verify(orderRepo).save(any())
    }

    @Test
    fun `delete throws when not exists`() {
        whenever(orderRepo.existsById(1)).thenReturn(false)
        assertThrows(NotFoundException::class.java) { service.delete(1) }
    }

    @Test
    fun `delete calls repo`() {
        whenever(orderRepo.existsById(1)).thenReturn(true)
        service.delete(1)
        verify(orderRepo).deleteById(1)
    }

    @Test
    fun `addItem throws when order missing`() {
        whenever(orderRepo.findById(1)).thenReturn(Optional.empty())
        assertThrows(NotFoundException::class.java) { service.addItem(1, AddOrderItemRequest(2, 1)) }
    }

    @Test
    fun `addItem throws when product missing`() {
        whenever(orderRepo.findById(1)).thenReturn(Optional.of(OrderEntity(1, "A", "CREATED")))
        whenever(productRepo.findById(2)).thenReturn(Optional.empty())
        assertThrows(NotFoundException::class.java) { service.addItem(1, AddOrderItemRequest(2, 1)) }
    }

    @Test
    fun `addItem saves item`() {
        val order = OrderEntity(1, "A", "CREATED")
        val product = ProductEntity(2, "P", "D", BigDecimal("1.00"))

        whenever(orderRepo.findById(1)).thenReturn(Optional.of(order))
        whenever(productRepo.findById(2)).thenReturn(Optional.of(product))

        val captor = argumentCaptor<OrderItemEntity>()
        whenever(itemRepo.save(captor.capture())).thenAnswer {
            captor.firstValue.copy(id = 10)
        }

        val res = service.addItem(1, AddOrderItemRequest(2, 3))
        assertEquals(10, res.id)
        assertEquals(3, res.quantity)
        assertEquals(2, res.product.id)
        verify(itemRepo).save(any())
    }

    @Test
    fun `listItems throws when order not exists`() {
        whenever(orderRepo.existsById(1)).thenReturn(false)
        assertThrows(NotFoundException::class.java) { service.listItems(1) }
    }

    @Test
    fun `listItems returns mapped list`() {
        val product = ProductEntity(2, "P", "D", BigDecimal("1.00"))
        val order = OrderEntity(1, "A", "CREATED")

        whenever(orderRepo.existsById(1)).thenReturn(true)
        whenever(itemRepo.findAllByOrderId(1)).thenReturn(listOf(OrderItemEntity(10, order, product, 2)))

        val res = service.listItems(1)
        assertEquals(1, res.size)
        assertEquals(10, res[0].id)
        assertEquals(2, res[0].quantity)
        verify(itemRepo).findAllByOrderId(1)
    }
}

