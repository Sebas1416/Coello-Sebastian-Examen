package com.foodexpress.foodexpress_api.service;

import com.foodexpress.foodexpress_api.model.Repartidor;
import com.foodexpress.foodexpress_api.repository.RepartidorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RepartidorService {

    private final RepartidorRepository repartidorRepository;

    public RepartidorService(RepartidorRepository repartidorRepository) {
        this.repartidorRepository = repartidorRepository;
    }

    public List<Repartidor> listarTodos() {
        return repartidorRepository.findAll();
    }

    public Repartidor guardar(Repartidor repartidor) {
        return repartidorRepository.save(repartidor);
    }

    public Repartidor actualizar(Long id, Repartidor actualizado) {
        Repartidor repartidor = repartidorRepository.findById(id).orElseThrow();
        repartidor.setNombre(actualizado.getNombre());
        repartidor.setTelefono(actualizado.getTelefono());
        return repartidorRepository.save(repartidor);
    }

    public void eliminar(Long id) {
        repartidorRepository.deleteById(id);
    }
}