package com.s1.ventas.mapper;

import com.s1.ventas.dto.request.ProductoRequestDTO;
import com.s1.ventas.dto.response.ProductoResponseDTO;
import com.s1.ventas.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public ProductoResponseDTO entidadADTO(Producto producto) {
        if(producto == null) return null;
        return new ProductoResponseDTO(
                producto.getId(), producto.getNombre(),producto.getDescripcion(),
                producto.getStock(), producto.getPrecio()
        );
    }

    public Producto DTOAentidad(ProductoRequestDTO dto) {
        if(dto == null) return null;
        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setDescripcion(dto.descripcion());
        p.setStock(dto.stock());
        p.setPrecio(dto.precio());
        return p;
    }

    public void actualizarEntidadDesdeDTO (Producto producto, ProductoRequestDTO dto) {
        if(producto == null || dto == null) return;
        producto.setNombre(dto.nombre());
        producto.setDescripcion(dto.descripcion());
        producto.setStock(dto.stock());
        producto.setPrecio(dto.precio());
    }

}
