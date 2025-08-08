package com.api.flujoVenta.repository;

import com.api.flujoVenta.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto,Long>  {
}
