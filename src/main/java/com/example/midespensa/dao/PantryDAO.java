package com.example.midespensa.dao;

import com.example.midespensa.entities.PantryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PantryDAO extends JpaRepository<PantryEntity, Integer> {
    // Solo con extender JpaRepository, ya tenemos los métodos para guardar, borrar y buscar despensas.
}