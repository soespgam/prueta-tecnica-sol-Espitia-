package com.api.flujoVenta.service;

import com.api.flujoVenta.model.DetalleVenta;
import com.api.flujoVenta.model.Vendedor;
import com.api.flujoVenta.repository.DetalleVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleService {
    @Autowired
    private DetalleVentaRepository detalleVentaRepository;

    public List<DetalleVenta> getAllDetailsSale() {
        return detalleVentaRepository.findAll();
    }

}
