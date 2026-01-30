package ec.puce.filavirtual.service

import ec.puce.filavirtual.dto.CreateProductRequest
import ec.puce.filavirtual.dto.ProductResponse
import ec.puce.filavirtual.mapper.ProductMapper
import ec.puce.filavirtual.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(private val repo: ProductRepository) {

    fun create(req: CreateProductRequest): ProductResponse {
        val saved = repo.save(ProductMapper.toEntity(req))
        return ProductMapper.toResponse(saved)
    }

    fun list(): List<ProductResponse> =
        repo.findAll().map(ProductMapper::toResponse)
}
