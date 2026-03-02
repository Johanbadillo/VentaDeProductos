package com.s1.ventas.dto.request;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductoRequestDTO(
        @NotNull(message = "El espacio no puede ser null")
        String nombre,
        String descripcion,
        Integer stock,
        BigDecimal precio
) {
}
