package ec.puce.filavirtual.controller

import ec.puce.filavirtual.dto.CreateProductRequest
import ec.puce.filavirtual.dto.ProductResponse
import ec.puce.filavirtual.service.ProductService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/products")
class ProductController(private val service: ProductService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody @Valid req: CreateProductRequest): ProductResponse = service.create(req)

    @GetMapping
    fun list(): List<ProductResponse> = service.list()
}
