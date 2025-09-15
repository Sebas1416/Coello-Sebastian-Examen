package com.foodexpress.foodexpress_api.controller;

import com.foodexpress.foodexpress_api.model.Pedido;
import com.foodexpress.foodexpress_api.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @Operation(summary = "Listar todos los pedidos")
    @GetMapping
    public List<Pedido> listar() {
        return pedidoService.listarTodos();
    }

    @Operation(summary = "Crear un nuevo pedido")
    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {
        return pedidoService.guardar(pedido);
    }

    @Operation(summary = "Actualizar un pedido existente")
    @PutMapping("/{id}")
    public Pedido actualizar(@PathVariable Long id, @RequestBody Pedido pedido) {
        return pedidoService.actualizar(id, pedido);
    }

    @Operation(summary = "Eliminar un pedido por ID")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        pedidoService.eliminar(id);
    }
}