package com.s1.ventas.repository;

import com.s1.ventas.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VentaRepository extends JpaRepository<Venta, Long> {



    Long countById(Long id);

}
