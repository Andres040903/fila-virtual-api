package ec.puce.filavirtual.repository

import ec.puce.filavirtual.entity.OrderEntity
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository

interface OrderRepository : JpaRepository<OrderEntity, Long> {
    fun findByStatus(status: String, pageable: Pageable): Page<OrderEntity>
}
