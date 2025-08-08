package com.api.flujoVenta.service;

import com.api.flujoVenta.model.Producto;
import com.api.flujoVenta.model.Vendedor;
import com.api.flujoVenta.repository.VendedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VendedorService {

    @Autowired
    private VendedorRepository vendedorRepository;

    public List<Vendedor> getAllSellers() {
        return vendedorRepository.findAll();
    }

    public Vendedor createSeller(Vendedor vendedor) {
        return vendedorRepository.save(vendedor);
    }

    public Vendedor updateSeller(Vendedor vendedor) {
        return vendedorRepository.save(vendedor);
    }

    public void deleteSellerById(Long id) {
        vendedorRepository.deleteById(id);
    }

    public Optional<Vendedor> obtenerVendedorPorId(Long id) {
        return vendedorRepository.findById(id);
    }
}
