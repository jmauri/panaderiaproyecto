package com.panaderia.panaderia.controller;

import com.panaderia.panaderia.model.Ingrediente;
import com.panaderia.panaderia.service.IngredienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
public class IngredienteController {

    private final IngredienteService ingredienteService;

    public IngredienteController(IngredienteService ingredienteService) {
        this.ingredienteService = ingredienteService;
    }

    @GetMapping
    public List<Ingrediente> listarIngrediente() {
        return ingredienteService.listarIngrediente();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ingrediente> obtenerIngrediente(@PathVariable Long id) {
        return ingredienteService.obtenerIngrediente(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Ingrediente crear(@RequestBody Ingrediente ingrediente) {
        return ingredienteService.guardar(ingrediente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ingrediente> actualizar(@PathVariable Long id, @RequestBody Ingrediente ingrediente) {
        return ingredienteService.obtenerIngrediente(id)
                .map(i -> {
                    i.setNombre(ingrediente.getNombre());
                    i.setUnidadMedida(ingrediente.getUnidadMedida());
                    return ResponseEntity.ok(ingredienteService.guardar(i));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ingredienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}