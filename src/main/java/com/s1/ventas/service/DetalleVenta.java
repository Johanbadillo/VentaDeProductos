package com.s1.ventas.service;

import com.s1.ventas.dto.request.DetalleVentaRequestDTO;
import com.s1.ventas.dto.response.DetalleVentaResponseDTO;

import java.util.List;

public interface DetalleVenta {
    DetalleVentaResponseDTO guardarDetalleVenta(DetalleVentaRequestDTO dto);

    DetalleVentaResponseDTO actualizarDetalleVenta(DetalleVentaRequestDTO dto, Long id);

    void eliminarDetalleVenta(Long id);

    List<DetalleVentaResponseDTO> listarDetalles();

    DetalleVentaResponseDTO buscarPorId(Long id);

    List<DetalleVentaResponseDTO> buscarPorVentaId(Long ventaId);
}
