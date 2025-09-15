package com.foodexpress.foodexpress_api.service;

import com.foodexpress.foodexpress_api.model.Pedido;
import com.foodexpress.foodexpress_api.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido guardar(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public Pedido actualizar(Long id, Pedido actualizado) {
        Pedido pedido = pedidoRepository.findById(id).orElseThrow();
        pedido.setFecha(actualizado.getFecha());
        pedido.setEstado(actualizado.getEstado());
        pedido.setCliente(actualizado.getCliente());
        pedido.setRepartidor(actualizado.getRepartidor());
        pedido.setProductos(actualizado.getProductos());
        return pedidoRepository.save(pedido);
    }

    public void eliminar(Long id) {
        pedidoRepository.deleteById(id);
    }
}