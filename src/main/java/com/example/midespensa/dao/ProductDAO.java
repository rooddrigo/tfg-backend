package com.example.midespensa.dao;

import com.example.midespensa.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductDAO extends JpaRepository<ProductEntity, Integer> {

    // Al llamar el metodo así, él solo crea la consulta SQL
    // equivalente a "SELECT * FROM product WHERE pantry_id = ?"
    List<ProductEntity> findByPantryId(Integer pantryId);
}