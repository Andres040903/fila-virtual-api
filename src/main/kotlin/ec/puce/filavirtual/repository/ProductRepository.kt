package ec.puce.filavirtual.repository

import ec.puce.filavirtual.entity.ProductEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ProductRepository : JpaRepository<ProductEntity, Long>
