package com.panaderia.panaderia.service;

import com.panaderia.panaderia.model.Inventario;
import com.panaderia.panaderia.repository.InventarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventarioService {

    private final InventarioRepository inventarioRepository;

    public InventarioService(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }

    public List<Inventario> listarInventario() {
        return inventarioRepository.findAll();
    }

    public Optional<Inventario> obtenerInventeario(Long id) {
        return inventarioRepository.findById(id);
    }

    public Inventario guardar(Inventario inventario) {
        return inventarioRepository.save(inventario);
    }

    public Inventario actualizar(Long id, Inventario inventario) {
        return inventarioRepository.findById(id)
                .map(existing -> {
                    existing.setNombre(inventario.getNombre());
                    existing.setTipo(inventario.getTipo());
                    existing.setCantidad(inventario.getCantidad());
                    existing.setUnidadMedida(inventario.getUnidadMedida());
                    return inventarioRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado"));
    }

    public void eliminar(Long id) {
        inventarioRepository.deleteById(id);
    }
}
