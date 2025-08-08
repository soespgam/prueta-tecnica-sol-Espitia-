package com.api.flujoVenta.controller;

import com.api.flujoVenta.model.Venta;
import com.api.flujoVenta.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/Ventas")
public class VentaController {
    @Autowired
    private VentaService ventasService;

    @GetMapping
    public List<Venta> ListarVentas() {
        return ventasService.getAllSales();
    }

    @PostMapping
    public Venta crear(@RequestBody Venta venta) {
        return ventasService.createSale(venta);
    }

    @PutMapping("editar/{id}")
    public Venta actualizar(@RequestBody Venta venta, @PathVariable Long id) {
        venta.setIdVenta(id);
        return ventasService.updateSale(venta);
    }

    @DeleteMapping("eliminar/{id}")
    public void eliminar(@PathVariable Long id) {
        ventasService.deleteSaleById(id);
    }
}
