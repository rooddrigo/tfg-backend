package com.example.midespensa.controllerdto;

import java.time.LocalDate;

public class ProductDTO {

    private String name;
    private Integer quantity;
    private LocalDate purchaseDate;
    private Integer pantryId; // Ojo: recibimos un ID, no el objeto entero

    // Constructor vacío
    public ProductDTO() {}

    // Getters y Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }

    public Integer getPantryId() { return pantryId; }
    public void setPantryId(Integer pantryId) { this.pantryId = pantryId; }
}