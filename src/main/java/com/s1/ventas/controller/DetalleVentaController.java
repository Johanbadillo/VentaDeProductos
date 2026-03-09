package com.s1.ventas.controller;

import com.s1.ventas.dto.request.DetalleVentaRequestDTO;
import com.s1.ventas.dto.response.DetalleVentaResponseDTO;
import com.s1.ventas.service.impl.DetalleVentaImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Detalle Venta", description = "Procesa todo lo relacionado con detalle de venta")
@RestController
@RequestMapping("/api/detalleventa")
@RequiredArgsConstructor
public class DetalleVentaController {

    private final DetalleVentaImpl DetalleVentaService;

    @Operation(summary = "Guarda los detalles de venta",
            description = "Permite Guardar los detalle de venta")
    @PostMapping
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Detalle de venta creado exitosamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos no válidos / body mal estructurado"
            )
    }
    )
    public ResponseEntity<DetalleVentaResponseDTO> guardar(@RequestBody DetalleVentaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(DetalleVentaService.guardarDetalleVenta(dto));
    }

    @Operation(summary = "Actualiza los detalle de venta",
            description = "Permite Actualizar los detalle de venta")
    @PutMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Detalle de venta actualizado exitosamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos no válidos / body mal estructurado"
            )
    }
    )
    public ResponseEntity<DetalleVentaResponseDTO> actualizar(@RequestBody DetalleVentaRequestDTO dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(DetalleVentaService.actualizarDetalleVenta(dto, id));
    }

    @Operation(summary = "Lista los detalles de venta")
    @GetMapping
    public ResponseEntity<List<DetalleVentaResponseDTO>> listarTodos() {
        return ResponseEntity.ok().body(DetalleVentaService.listarDetalles());
    }

    @Operation(summary = "Buscar por ID los detalle de venta",
            description = "Busca por id")
    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Detalle de venta exitosamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos no válidos / body mal estructurado"
            )
    }
    )
    public ResponseEntity<DetalleVentaResponseDTO> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(DetalleVentaService.buscarPorId(id));
    }

    @Operation(summary = "Elimina los detalles de venta")
    @DeleteMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Detalle de venta eliminado exitosamente"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos no válidos / body mal estructurado"
            )
    }
    )
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        DetalleVentaService.eliminarDetalleVenta(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
