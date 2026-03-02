package com.s1.ventas.mapper;

import com.s1.ventas.dto.request.DetalleVentaRequestDTO;
import com.s1.ventas.dto.response.DetalleVentaResponseDTO;
import com.s1.ventas.dto.response.ProductoResponseDTO;
import com.s1.ventas.dto.response.VentaResponseDTO;
import com.s1.ventas.model.DetalleVenta;
import com.s1.ventas.model.Producto;
import com.s1.ventas.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class DetalleVentaMapper {

    public DetalleVentaResponseDTO entidadADTO(DetalleVenta detalleVenta, ProductoResponseDTO dtoP, VentaResponseDTO dtoV) {
        if (detalleVenta == null || dtoP == null || dtoV == null) return null;
        return new DetalleVentaResponseDTO(
                detalleVenta.getId(),
                detalleVenta.getCantidad(),
                detalleVenta.getSubtotal(),
                dtoV,
                dtoP
        );
    }

    public DetalleVenta DTOAentidad(DetalleVentaRequestDTO dto, Venta venta, Producto producto) {
        if (dto == null || venta == null || producto == null) return null;
        DetalleVenta dV = new DetalleVenta();
        dV.setCantidad(dto.cantidad());
        dV.setSubtotal(dto.subtotal());
        dV.setVenta(venta);
        dV.setProducto(producto);
        return dV;
    }

    public void actualizarEntidadDesdeDTO(DetalleVenta dv, DetalleVentaRequestDTO dto, Venta venta, Producto producto) {
        if (dv == null || dto == null || venta == null || producto == null) return;
        dv.setCantidad(dto.cantidad());
        dv.setSubtotal(dto.subtotal());
        dv.setProducto(producto);
        dv.setVenta(venta);
    }

}
