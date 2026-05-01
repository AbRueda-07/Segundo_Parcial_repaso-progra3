package edu.umg.programacion3.repaso.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MarcaRequest(
        @NotBlank
        @Size(max = 120)
        String nombre
) {
}
