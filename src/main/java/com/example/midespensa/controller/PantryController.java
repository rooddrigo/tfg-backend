package com.example.midespensa.controller;

import com.example.midespensa.entities.PantryEntity;
import com.example.midespensa.service.PantryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pantries")
public class PantryController {

    @Autowired
    private PantryService pantryService; // Ahora solo dependemos del Servicio

    @PostMapping("/owner/{ownerId}")
    public ResponseEntity<?> createPantry(@PathVariable Integer ownerId, @RequestBody PantryEntity newPantry) {
        PantryEntity saved = pantryService.createPantry(ownerId, newPantry);
        if (saved != null) {
            return ResponseEntity.ok(saved);
        }
        return ResponseEntity.badRequest().body("Dueño no encontrado");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePantry(@PathVariable Integer id, @RequestBody PantryEntity updatedPantry) {
        PantryEntity saved = pantryService.updatePantry(id, updatedPantry);
        if (saved != null) {
            return ResponseEntity.ok(saved);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePantry(@PathVariable Integer id) {
        pantryService.deletePantry(id);
        return ResponseEntity.ok().build();
    }
}