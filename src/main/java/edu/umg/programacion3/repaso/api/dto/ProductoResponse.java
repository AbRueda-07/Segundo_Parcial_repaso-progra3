package edu.umg.programacion3.repaso.api.dto;

import java.math.BigDecimal;

public record ProductoResponse(
        Long id,
        String nombre,
        String sku,
        BigDecimal precioUnitario,
        int stock,
        Long marcaId,
        String marcaNombre,
        Long categoriaId,
        String categoriaNombre
) {

}
