package com.panaderia.panaderia.service;

import com.panaderia.panaderia.model.Ingrediente;
import com.panaderia.panaderia.repository.IngredienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IngredienteService {

    private final IngredienteRepository ingredienteRepository;

    public IngredienteService(IngredienteRepository ingredienteRepository) {
        this.ingredienteRepository = ingredienteRepository;
    }

    public List<Ingrediente> listarIngrediente() {
        return ingredienteRepository.findAll();
    }

    public Optional<Ingrediente> obtenerIngrediente(Long id) {
        return ingredienteRepository.findById(id);
    }

    public Ingrediente guardar(Ingrediente ingrediente) {
        return ingredienteRepository.save(ingrediente);
    }

    public void eliminar(Long id) {
        ingredienteRepository.deleteById(id);
    }
}
