package com.foodexpress.foodexpress_api.controller;

import com.foodexpress.foodexpress_api.model.Repartidor;
import com.foodexpress.foodexpress_api.service.RepartidorService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/repartidores")
public class RepartidorController {

    private final RepartidorService repartidorService;

    public RepartidorController(RepartidorService repartidorService) {
        this.repartidorService = repartidorService;
    }

    @Operation(summary = "Listar todos los repartidores")
    @GetMapping
    public List<Repartidor> listar() {
        return repartidorService.listarTodos();
    }

    @Operation(summary = "Crear un nuevo repartidor")
    @PostMapping
    public Repartidor crear(@RequestBody Repartidor repartidor) {
        return repartidorService.guardar(repartidor);
    }

    @Operation(summary = "Actualizar un repartidor existente")
    @PutMapping("/{id}")
    public Repartidor actualizar(@PathVariable Long id, @RequestBody Repartidor repartidor) {
        return repartidorService.actualizar(id, repartidor);
    }

    @Operation(summary = "Eliminar un repartidor por ID")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repartidorService.eliminar(id);
    }
}