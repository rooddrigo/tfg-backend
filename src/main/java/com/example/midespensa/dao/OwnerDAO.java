package com.example.midespensa.dao;

import com.example.midespensa.entities.OwnerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface OwnerDAO extends JpaRepository<OwnerEntity, Integer> {
    // Buscamos por el nombre de usuario exacto de tu SQL
    Optional<OwnerEntity> findByUserName(String userName);
}