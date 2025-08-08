package com.api.flujoVenta.service;

import com.api.flujoVenta.model.Producto;
import com.api.flujoVenta.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> getAllProducts(){
        return productoRepository.findAll();
    }

    public Producto createProduct(Producto producto){
        return productoRepository.save(producto);
    }

    public Producto updateProduct(Producto producto){
        return productoRepository.save(producto);
    }

    public void deleteProductById(Long id){
        productoRepository.deleteById(id);
    }

    public Optional<Producto> obtenerProductoPorId(Long id) {
        return productoRepository.findById(id);
    }
}
