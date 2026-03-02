package com.s1.ventas.service;

import com.s1.ventas.dto.request.VentaRequestDTO;
import com.s1.ventas.dto.response.VentaResponseDTO;

import java.util.List;

public interface VentaService {
    VentaResponseDTO guardarVenta(VentaRequestDTO dto) ;

    VentaResponseDTO actualizarVenta(VentaRequestDTO dto, Long id);

    void eliminarVenta(Long id);

    List<VentaResponseDTO> buscarVentas();

    List<VentaResponseDTO> buscarCliente(String cliente);

    VentaResponseDTO buscarPorId(Long id);
}
