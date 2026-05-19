package com.example.midespensa.service;

import com.example.midespensa.controllerdto.RegisterDTO;
import com.example.midespensa.dao.OwnerDAO;
import com.example.midespensa.entities.OwnerEntity;
import com.example.midespensa.entities.PantryEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class OwnerService {

    @Autowired
    private OwnerDAO ownerDAO;

    public OwnerEntity login(String userName, String password) {
        Optional<OwnerEntity> owner = ownerDAO.findByUserName(userName);

        // Comparamos el password que llega con el de la base de datos
        if (owner.isPresent() && owner.get().getPassword().equals(password)) {
            return owner.get();
        }
        return null;
    }

    // --- NUEVO MÉTODO PARA REGISTRAR USUARIOS ---
    public OwnerEntity register(RegisterDTO dto) {
        // 1. Comprobamos si el usuario ya existe para no duplicarlo
        if (ownerDAO.findByUserName(dto.getUserName()).isPresent()) {
            return null; // Ya existe alguien con ese user_name
        }

        // 2. Creamos el nuevo dueño
        OwnerEntity newOwner = new OwnerEntity();
        newOwner.setUserName(dto.getUserName());
        newOwner.setName(dto.getName());
        newOwner.setSurname(dto.getSurname());
        newOwner.setPassword(dto.getPassword());
        newOwner.setCreationDate(LocalDate.now()); // Fecha de hoy automática

        // 3. Le creamos su primera despensa por defecto
        PantryEntity defaultPantry = new PantryEntity();
        defaultPantry.setName("Mi Primera Despensa");
        defaultPantry.setOwner(newOwner); // Enlazamos la despensa con el dueño

        // 4. Metemos la despensa en la lista del dueño
        newOwner.setPantries(new ArrayList<>());
        newOwner.getPantries().add(defaultPantry);

        // 5. Guardamos todo en la base de datos de golpe (¡Gracias a CascadeType.ALL!)
        return ownerDAO.save(newOwner);
    }
    // ... dentro de OwnerService, abajo del todo
    public java.util.List<OwnerEntity> getAllOwners() {
        return ownerDAO.findAll();
    }

    public void deleteOwner(Integer id) {
        ownerDAO.deleteById(id);
    }
}