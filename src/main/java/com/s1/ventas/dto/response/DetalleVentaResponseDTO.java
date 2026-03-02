package com.s1.ventas.dto.response;

import java.math.BigDecimal;

public record DetalleVentaResponseDTO(
        Long id, Integer cantidad, BigDecimal subtotal, VentaResponseDTO venta, ProductoResponseDTO producto
) {
}
