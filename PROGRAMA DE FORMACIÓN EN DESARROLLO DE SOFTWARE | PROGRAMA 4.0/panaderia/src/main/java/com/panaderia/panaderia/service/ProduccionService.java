package com.panaderia.panaderia.service;

import com.panaderia.panaderia.model.Inventario;
import com.panaderia.panaderia.model.Produccion;
import com.panaderia.panaderia.repository.InventarioRepository;
import com.panaderia.panaderia.repository.ProduccionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProduccionService {

    private final ProduccionRepository produccionRepository;
    private final InventarioRepository inventarioRepository;

    public ProduccionService(ProduccionRepository produccionRepository, InventarioRepository inventarioRepository) {
        this.produccionRepository = produccionRepository;
        this.inventarioRepository = inventarioRepository;
    }

    public List<Produccion> listarProduccion() {
        return produccionRepository.findAll();
    }

    public Optional<Produccion> obtenerProduccion(Long id) {
        return produccionRepository.findById(id);
    }

    public Produccion guardar(Produccion produccion) {
        // Descontar insumo del inventario
        Optional<Inventario> insumoOpt = inventarioRepository.findAll().stream()
                .filter(i -> i.getNombre().equalsIgnoreCase(produccion.getInsumo()) && i.getTipo().equalsIgnoreCase("INSUMO"))
                .findFirst();

        if (insumoOpt.isEmpty()) {
            throw new RuntimeException("Insumo no encontrado en inventario");
        }

        Inventario insumo = insumoOpt.get();
        if (insumo.getCantidad() < produccion.getCantidadInsumo()) {
            throw new RuntimeException("Cantidad insuficiente de insumo en inventario");
        }
        insumo.setCantidad(insumo.getCantidad() - produccion.getCantidadInsumo());
        inventarioRepository.save(insumo);

        // Sumar producto al inventario
        Optional<Inventario> productoOpt = inventarioRepository.findAll().stream()
                .filter(i -> i.getNombre().equalsIgnoreCase(produccion.getProducto()) && i.getTipo().equalsIgnoreCase("PRODUCTO"))
                .findFirst();

        Inventario producto;
        if (productoOpt.isPresent()) {
            producto = productoOpt.get();
            producto.setCantidad(producto.getCantidad() + produccion.getCantidad());
        } else {
            producto = new Inventario();
            producto.setNombre(produccion.getProducto());
            producto.setTipo("PRODUCTO");
            producto.setCantidad(produccion.getCantidad());
            producto.setUnidadMedida(produccion.getUnidadMedida());
        }
        inventarioRepository.save(producto);

        // Guardar producción
        produccion.setFechaProduccion(LocalDateTime.now());
        return produccionRepository.save(produccion);
    }

    public Produccion actualizar(Long id, Produccion produccion) {
        return produccionRepository.findById(id)
                .map(existing -> {
                    existing.setProducto(produccion.getProducto());
                    existing.setCantidad(produccion.getCantidad());
                    existing.setUnidadMedida(produccion.getUnidadMedida());
                    existing.setInsumo(produccion.getInsumo());
                    existing.setCantidadInsumo(produccion.getCantidadInsumo());
                    existing.setUnidadMedidaInsumo(produccion.getUnidadMedidaInsumo());
                    return produccionRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Producción no encontrada"));
    }

    public void eliminar(Long id) {
        produccionRepository.deleteById(id);
    }
}
