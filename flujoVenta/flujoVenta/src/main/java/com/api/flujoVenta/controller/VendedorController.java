package com.api.flujoVenta.controller;

import com.api.flujoVenta.model.Producto;
import com.api.flujoVenta.model.Vendedor;
import com.api.flujoVenta.service.VendedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/Vendedores")
public class VendedorController {
    @Autowired
    private VendedorService vendedorService;

    @GetMapping
    public List<Vendedor> ListarVendedores(){
        return vendedorService.getAllSellers();
    }

    @PostMapping
    public Vendedor crear(@RequestBody Vendedor vendedor){
        return vendedorService.createSeller(vendedor);
    }

    @PutMapping ("editar/{id}")
    public Vendedor actualizar(@RequestBody Vendedor vendedor , @PathVariable Long id){
        vendedor.setIdVendedor(id);
        return vendedorService.updateSeller(vendedor);
    }

    @DeleteMapping("eliminar/{id}")
    public void eliminar(@PathVariable Long id){
        vendedorService.deleteSellerById(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vendedor> obtenerVendedor(@PathVariable Long id) {
        Optional<Vendedor> vendedor = vendedorService.obtenerVendedorPorId(id);
        if (Vendedor.isPresent()) {
            return ResponseEntity.ok(Vendedor.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
