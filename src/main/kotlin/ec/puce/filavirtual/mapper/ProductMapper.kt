package ec.puce.filavirtual.mapper

import ec.puce.filavirtual.dto.CreateProductRequest
import ec.puce.filavirtual.dto.ProductResponse
import ec.puce.filavirtual.entity.ProductEntity

object ProductMapper {
    fun toEntity(req: CreateProductRequest) = ProductEntity(
        name = req.name,
        description = req.description,
        price = req.price
    )

    fun toResponse(e: ProductEntity) = ProductResponse(
        id = e.id,
        name = e.name,
        description = e.description,
        price = e.price
    )
}
