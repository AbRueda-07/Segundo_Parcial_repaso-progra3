package edu.umg.programacion3.repaso.api.dto;

import jakarta.validation.constraints.NotNull;

/**
 * Cantidad a sumar al stock (puede ser negativa para una salida; el stock final no puede quedar negativo).
 */
public record AjusteStockRequest(
        @NotNull
        Integer delta
) {
}
