package com.api.flujoVenta.repository;

import com.api.flujoVenta.model.Vendedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendedorRepository  extends JpaRepository<Vendedor,Long> {
}
