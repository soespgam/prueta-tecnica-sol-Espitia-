package com.api.flujoVenta.controller;

import com.api.flujoVenta.model.DetalleVenta;
import com.api.flujoVenta.service.DetalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/DetalleVenta")
public class DetalleVentaController {
    @Autowired
    private DetalleService detalleService;

    @GetMapping
    public List<DetalleVenta> ListarDetallesVenta(){
        return detalleService.getAllDetailsSale();
    }

}
