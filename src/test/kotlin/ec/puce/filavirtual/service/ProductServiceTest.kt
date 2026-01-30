package ec.puce.filavirtual.service

import ec.puce.filavirtual.dto.CreateProductRequest
import ec.puce.filavirtual.entity.ProductEntity
import ec.puce.filavirtual.repository.ProductRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.argumentCaptor
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.math.BigDecimal

class ProductServiceTest {

    private val repo = mock<ProductRepository>()
    private val service = ProductService(repo)

    @Test
    fun `create returns response`() {
        val req = CreateProductRequest("Papas", "Deliciosas", BigDecimal("3.50"))

        val captor = argumentCaptor<ProductEntity>()
        whenever(repo.save(captor.capture())).thenAnswer {
            captor.firstValue.copy(id = 1)
        }

        val res = service.create(req)

        assertEquals(1, res.id)
        assertEquals("Papas", res.name)
        verify(repo).save(any())
    }

    @Test
    fun `list returns mapped responses`() {
        whenever(repo.findAll()).thenReturn(listOf(ProductEntity(1, "A", "B", BigDecimal("1.00"))))

        val res = service.list()

        assertEquals(1, res.size)
        assertEquals("A", res[0].name)
        verify(repo).findAll()
    }
}

