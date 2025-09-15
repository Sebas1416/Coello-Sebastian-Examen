package com.foodexpress.foodexpress_api.repository;

import com.foodexpress.foodexpress_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}