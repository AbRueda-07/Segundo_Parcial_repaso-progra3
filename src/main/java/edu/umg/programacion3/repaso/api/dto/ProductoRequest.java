package edu.umg.programacion3.repaso.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductoRequest(
        @NotBlank
        @Size(max = 200)
        String nombre,

        @NotBlank
        @Size(max = 64)
        String sku,

        @NotNull
        @DecimalMin(value = "0.01", inclusive = true, message = "El precio debe ser mayor que 0")
        BigDecimal precioUnitario,

        @NotNull
        @Min(0)
        Integer stock,

        @NotNull
        Long marcaId,
        
        
        @NotNull
        Long categoriaId,
        String categoriaNombre
        
        
) {
}
