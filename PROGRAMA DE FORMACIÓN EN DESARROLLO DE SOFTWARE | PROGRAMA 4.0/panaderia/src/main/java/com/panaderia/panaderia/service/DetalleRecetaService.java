package com.panaderia.panaderia.service;

import com.panaderia.panaderia.model.DetalleReceta;
import com.panaderia.panaderia.repository.DetalleRecetaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleRecetaService {

    private final DetalleRecetaRepository detalleRecetaRepository;

    public DetalleRecetaService(DetalleRecetaRepository detalleRecetaRepository) {
        this.detalleRecetaRepository = detalleRecetaRepository;
    }

    public List<DetalleReceta> listarDetalleReceta() {
        return detalleRecetaRepository.findAll();
    }

    public Optional<DetalleReceta> obtenerDetalleReceta(Long id) {
        return detalleRecetaRepository.findById(id);
    }

    public DetalleReceta guardar(DetalleReceta detalleReceta) {
        return detalleRecetaRepository.save(detalleReceta);
    }

    public void eliminar(Long id) {
        detalleRecetaRepository.deleteById(id);
    }
}
