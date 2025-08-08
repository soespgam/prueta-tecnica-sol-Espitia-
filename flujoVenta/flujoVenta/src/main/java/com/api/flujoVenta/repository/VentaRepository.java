package com.api.flujoVenta.repository;

import com.api.flujoVenta.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository  extends JpaRepository<Venta,Long> {
}
