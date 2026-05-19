package com.example.midespensa.controller;

import com.example.midespensa.controllerdto.LoginDTO;
import com.example.midespensa.controllerdto.RegisterDTO;
import com.example.midespensa.entities.OwnerEntity;
import com.example.midespensa.service.OwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {

    @Autowired
    private OwnerService ownerService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        OwnerEntity owner = ownerService.login(loginDTO.getUserName(), loginDTO.getPassword());

        if (owner != null) {
            return ResponseEntity.ok(owner);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario o contraseña incorrectos");
        }
    }

    // --- NUEVA RUTA PARA EL REGISTRO DE USUARIOS ---
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDTO registerDTO) {
        OwnerEntity newOwner = ownerService.register(registerDTO);

        if (newOwner != null) {
            // Devuelve 201 CREATED si ha ido bien
            return ResponseEntity.status(HttpStatus.CREATED).body(newOwner);
        } else {
            // Devuelve 400 BAD REQUEST si el usuario ya existe
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("El nombre de usuario ya está en uso");
        }
    }

    // ... dentro de OwnerController, abajo del todo
    @GetMapping("/all")
    public ResponseEntity<?> getAllOwners() {
        return ResponseEntity.ok(ownerService.getAllOwners());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOwner(@PathVariable Integer id) {
        ownerService.deleteOwner(id);
        return ResponseEntity.ok().build();
    }
}