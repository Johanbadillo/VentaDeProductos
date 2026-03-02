package com.s1.ventas.mapper;

import com.s1.ventas.dto.request.VentaRequestDTO;
import com.s1.ventas.dto.response.VentaResponseDTO;
import com.s1.ventas.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class VentaMapper {

    public VentaResponseDTO entidadADTO(Venta venta) {
        if(venta == null) return null;
        return new VentaResponseDTO(
                venta.getId(),venta.getTotal(), venta.getFecha()
        );
    }

    public Venta DTOAentidad(VentaRequestDTO dto) {
        if(dto == null) return null;
        Venta v = new Venta();
        v.setTotal(dto.total());
        v.setFecha(dto.fecha());
        return v;
    }

    public void actualizarEntidadDesdeDTO (Venta venta, VentaRequestDTO dto) {
        if(venta == null || dto == null) return;
        venta.setFecha(dto.fecha());
        venta.setTotal(dto.total());
        venta.setFecha(dto.fecha());
    }

}
