package com.panaderia.panaderia.service;

import com.panaderia.panaderia.model.Receta;
import com.panaderia.panaderia.repository.RecetaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecetaService {

    private final RecetaRepository recetaRepository;

    public RecetaService(RecetaRepository recetaRepository) {
        this.recetaRepository = recetaRepository;
    }

    public List<Receta> listarReceta() {
        return recetaRepository.findAll();
    }

    public Optional<Receta> obtenerReceta(Long id) {
        return recetaRepository.findById(id);
    }

    public Receta guardar(Receta receta) {
        return recetaRepository.save(receta);
    }

    public void eliminar(Long id) {
        recetaRepository.deleteById(id);
    }
}
