package com.api.flujoVenta.service;

import com.api.flujoVenta.model.Venta;
import com.api.flujoVenta.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    public List<Venta> getAllSales() {
        return ventaRepository.findAll();
    }

    public Venta createSale(Venta venta) {
        return ventaRepository.save(venta);
    }

    public Venta updateSale(Venta venta) {
        return ventaRepository.save(venta);
    }

    public void deleteSaleById(Long id) {
        ventaRepository.deleteById(id);
    }
}
