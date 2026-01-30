package ec.puce.filavirtual.entity

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "orders")
data class OrderEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(name = "customer_name", nullable = false)
    val customerName: String,

    @Column(name = "status", nullable = false)
    val status: String = "CREATED",

    @Column(name = "created_at", nullable = false)
    val createdAt: Instant = Instant.now()
)
