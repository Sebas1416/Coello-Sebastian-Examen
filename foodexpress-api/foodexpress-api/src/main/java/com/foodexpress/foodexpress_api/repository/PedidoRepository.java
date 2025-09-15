package com.foodexpress.foodexpress_api.repository;

import com.foodexpress.foodexpress_api.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}