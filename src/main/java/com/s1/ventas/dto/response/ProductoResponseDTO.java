package com.s1.ventas.dto.response;

import java.math.BigDecimal;

public record ProductoResponseDTO(
        Long id, String nombre, String descripcion, Integer stock, BigDecimal precio
) {
}
