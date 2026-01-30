package ec.puce.filavirtual.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal

data class CreateProductRequest(
    @field:NotBlank val name: String,
    @field:NotBlank val description: String,
    @field:NotNull val price: BigDecimal
)

data class ProductResponse(
    val id: Long,
    val name: String,
    val description: String,
    val price: BigDecimal
)
