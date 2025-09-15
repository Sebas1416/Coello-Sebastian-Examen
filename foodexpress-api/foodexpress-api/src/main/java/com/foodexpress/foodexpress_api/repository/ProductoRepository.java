package com.foodexpress.foodexpress_api.repository;

import com.foodexpress.foodexpress_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}