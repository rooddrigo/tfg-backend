package com.example.midespensa.service;

import com.example.midespensa.dao.OwnerDAO;
import com.example.midespensa.dao.PantryDAO;
import com.example.midespensa.entities.OwnerEntity;
import com.example.midespensa.entities.PantryEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PantryService {

    @Autowired
    private PantryDAO pantryDAO;

    @Autowired
    private OwnerDAO ownerDAO;

    public PantryEntity createPantry(Integer ownerId, PantryEntity newPantry) {
        Optional<OwnerEntity> owner = ownerDAO.findById(ownerId);
        if (owner.isPresent()) {
            newPantry.setOwner(owner.get());
            return pantryDAO.save(newPantry);
        }
        return null;
    }

    public PantryEntity updatePantry(Integer id, PantryEntity updatedPantry) {
        Optional<PantryEntity> existing = pantryDAO.findById(id);
        if (existing.isPresent()) {
            PantryEntity pantry = existing.get();
            pantry.setName(updatedPantry.getName());
            return pantryDAO.save(pantry);
        }
        return null;
    }

    public void deletePantry(Integer id) {
        pantryDAO.deleteById(id);
    }
}