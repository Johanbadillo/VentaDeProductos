package com.s1.ventas.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VentaResponseDTO(
        Long id, BigDecimal total, LocalDateTime fecha
) {
}
