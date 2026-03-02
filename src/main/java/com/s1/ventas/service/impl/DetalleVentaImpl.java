package com.s1.ventas.service.impl;


import com.s1.ventas.dto.request.DetalleVentaRequestDTO;
import com.s1.ventas.dto.response.DetalleVentaResponseDTO;
import com.s1.ventas.service.DetalleVenta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleVentaImpl implements DetalleVenta {

    @Override
    public DetalleVentaResponseDTO guardarDetalleVenta(DetalleVentaRequestDTO dto) {
        return null;
    }

    @Override
    public DetalleVentaResponseDTO actualizarDetalleVenta(DetalleVentaRequestDTO dto, Long id) {
        return null;
    }

    @Override
    public void eliminarDetalleVenta(Long id) {

    }

    @Override
    public List<DetalleVentaResponseDTO> listarDetalles() {
        return null;
    }

    @Override
    public DetalleVentaResponseDTO buscarPorId(Long id) {
        return null;
    }

    @Override
    public List<DetalleVentaResponseDTO> buscarPorVentaId(Long ventaId) {
        return null;
    }
}
