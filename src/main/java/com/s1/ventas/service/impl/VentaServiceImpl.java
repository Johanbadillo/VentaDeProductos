package com.s1.ventas.service.impl;

import com.s1.ventas.dto.request.VentaRequestDTO;
import com.s1.ventas.dto.response.VentaResponseDTO;
import com.s1.ventas.mapper.VentaMapper;
import com.s1.ventas.model.Venta;
import com.s1.ventas.repository.VentaRepository;
import com.s1.ventas.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {
    private final VentaMapper ventaMapper;
    private final VentaRepository ventaRepository;

    @Override
    public VentaResponseDTO guardarVenta(VentaRequestDTO dto) {
        Venta v = ventaMapper.DTOAentidad(dto);
        Venta v_insert = ventaRepository.save(v);
        return ventaMapper.entidadADTO(v_insert);
    }

    @Override
    public VentaResponseDTO actualizarVenta(VentaRequestDTO dto, Long id) {
        Venta v = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe la venta con el id: " + id));
        ventaMapper.actualizarEntidadDesdeDTO(v, dto);
        Venta v_actualizada = ventaRepository.save(v);
        return ventaMapper.entidadADTO(v_actualizada);
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta v = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe la venta con el id: " + id));
        ventaRepository.delete(v);
    }

    @Override
    public List<VentaResponseDTO> buscarVentas() {
        return ventaRepository.findAll().stream()
                .map(ventaMapper::entidadADTO)
                .toList();
    }

    @Override
    public List<VentaResponseDTO> buscarCliente(String cliente) {
        return ventaRepository.findAllByClienteIgnoreCase(cliente).stream()
                .map(ventaMapper::entidadADTO)
                .toList();
    }

    @Override
    public VentaResponseDTO buscarPorId(Long id) {
        Venta v = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe la venta con el id: " + id));
        return ventaMapper.entidadADTO(v);
    }

}
