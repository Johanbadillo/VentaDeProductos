package com.s1.ventas.dto.request;

import java.math.BigDecimal;

public record DetalleVentaRequestDTO(
        Integer cantidad,
        BigDecimal subtotal,
        Long ventaId,
        Long productoId
) {
}
