package com.foodexpress.foodexpress_api.repository;

import com.foodexpress.foodexpress_api.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}