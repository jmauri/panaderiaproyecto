package com.panaderia.panaderia.controller;

import com.panaderia.panaderia.model.Produccion;
import com.panaderia.panaderia.service.ProduccionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produccion")
public class ProduccionController {

    private final ProduccionService produccionService;

    public ProduccionController(ProduccionService produccionService) {
        this.produccionService = produccionService;
    }

    @GetMapping
    public List<Produccion> listarProduccion() {
        return produccionService.listarProduccion();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produccion> obtenerProduccion(@PathVariable Long id) {
        return produccionService.obtenerProduccion(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Produccion> crear(@RequestBody Produccion produccion) {
        try {
            return ResponseEntity.ok(produccionService.guardar(produccion));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produccion> actualizar(@PathVariable Long id, @RequestBody Produccion produccion) {
        try {
            return ResponseEntity.ok(produccionService.actualizar(id, produccion));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        produccionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
