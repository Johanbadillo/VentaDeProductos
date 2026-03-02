package com.s1.ventas.repository;

import com.s1.ventas.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Producto findByNombreIgnoreCase(String nombre);
    boolean existsByNombreIgnoreCase(String nombre);
    Long countByNombreIgnoreCase(String nombre);
}
