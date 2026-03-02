package com.s1.ventas.service.impl;

import com.s1.ventas.dto.request.ProductoRequestDTO;
import com.s1.ventas.dto.response.ProductoResponseDTO;
import com.s1.ventas.mapper.ProductoMapper;
import com.s1.ventas.model.Producto;
import com.s1.ventas.repository.ProductoRepository;
import com.s1.ventas.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    private final ProductoMapper productoMapper;
    private final ProductoRepository productoRepository;

    @Override
    public ProductoResponseDTO guardarProducto(ProductoRequestDTO dto) {
        Producto p = productoMapper.DTOAentidad(dto);
        Producto p_insert = productoRepository.save(p);
        return productoMapper.entidadADTO(p_insert);
    }

    @Override
    public ProductoResponseDTO actualizarProducto(ProductoRequestDTO dto, Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id));
        productoMapper.actualizarEntidadDesdeDTO(p, dto);
        Producto p_actualizado = productoRepository.save(p);
        return productoMapper.entidadADTO(p_actualizado);
    }

    @Override
    public void eliminarProducto(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id));
        productoRepository.delete(p);
    }

    @Override
    public List<ProductoResponseDTO> buscarTodos() {
        return productoRepository.findAll().stream()
                .map(productoMapper::entidadADTO)
                .toList();
    }

    @Override
    public ProductoResponseDTO buscarPorId(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el producto con el id: " + id));
        return productoMapper.entidadADTO(p);
    }

}
