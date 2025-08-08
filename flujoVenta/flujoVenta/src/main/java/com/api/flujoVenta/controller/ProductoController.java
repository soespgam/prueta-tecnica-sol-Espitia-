package com.api.flujoVenta.controller;

import com.api.flujoVenta.model.Producto;
import com.api.flujoVenta.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("api/Productos")
public class ProductoController {
    @Autowired
    private ProductoService productoService;

    @GetMapping
    public List<Producto> ListarProductos(){
        return productoService.getAllProducts();
    }

    @PostMapping
    public Producto crear(@RequestBody Producto producto){
        return productoService.createProduct(producto);
    }

    @PutMapping ("editar/{id}")
    public Producto actualizar(@RequestBody Producto producto , @PathVariable Long id){
        producto.setIdProducto(id);
        return productoService.updateProduct(producto);
    }

    @DeleteMapping("eliminar/{id}")
    public void eliminar(@PathVariable Long id){
        productoService.deleteProductById(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProducto(@PathVariable Long id) {
        Optional<Producto> producto = productoService.obtenerProductoPorId(id);
        if (producto.isPresent()) {
            return ResponseEntity.ok(producto.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
