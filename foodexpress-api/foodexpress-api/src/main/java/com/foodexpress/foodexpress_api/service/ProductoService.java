package com.foodexpress.foodexpress_api.service;

import com.foodexpress.foodexpress_api.model.Producto;
import com.foodexpress.foodexpress_api.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto actualizado) {
        Producto producto = productoRepository.findById(id).orElseThrow();
        producto.setNombre(actualizado.getNombre());
        producto.setPrecio(actualizado.getPrecio());
        producto.setCategoria(actualizado.getCategoria());
        return productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}