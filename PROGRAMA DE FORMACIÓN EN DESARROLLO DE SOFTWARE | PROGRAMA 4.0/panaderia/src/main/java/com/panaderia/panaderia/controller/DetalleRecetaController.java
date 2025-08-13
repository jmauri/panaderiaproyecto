package com.panaderia.panaderia.controller;

import com.panaderia.panaderia.model.DetalleReceta;
import com.panaderia.panaderia.service.DetalleRecetaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles-receta")
public class DetalleRecetaController {

    private final DetalleRecetaService detalleRecetaService;

    public DetalleRecetaController(DetalleRecetaService detalleRecetaService) {
        this.detalleRecetaService = detalleRecetaService;
    }

    @GetMapping
    public List<DetalleReceta> listarDetalleReceta() {
        return detalleRecetaService.listarDetalleReceta();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleReceta> obtenerDetalleReceta(@PathVariable Long id) {
        return detalleRecetaService.obtenerDetalleReceta(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DetalleReceta crear(@RequestBody DetalleReceta detalleReceta) {
        return detalleRecetaService.guardar(detalleReceta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleReceta> actualizar(@PathVariable Long id, @RequestBody DetalleReceta detalleReceta) {
        return detalleRecetaService.obtenerDetalleReceta(id)
                .map(d -> {
                    d.setCantidad(detalleReceta.getCantidad());
                    d.setPorcentajePanadero(detalleReceta.getPorcentajePanadero());
                    d.setReceta(detalleReceta.getReceta());
                    d.setIngrediente(detalleReceta.getIngrediente());
                    return ResponseEntity.ok(detalleRecetaService.guardar(d));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        detalleRecetaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}