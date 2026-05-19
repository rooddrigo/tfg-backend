package com.example.midespensa.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "product")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "purchase_date", nullable = false)
    private LocalDate purchaseDate;

    // Relación Muchos a Uno (Muchos productos pertenecen a una despensa)
    @ManyToOne
    @JoinColumn(name = "pantry_id", nullable = false)
    private PantryEntity pantry;

    // Constructor vacío
    public ProductEntity() {}

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }

    public PantryEntity getPantry() { return pantry; }
    public void setPantry(PantryEntity pantry) { this.pantry = pantry; }
}