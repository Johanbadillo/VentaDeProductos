package com.s1.ventas.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VentaRequestDTO(
        BigDecimal total,
        LocalDateTime fecha
) {
}
