package com.example.midespensa.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "pantry")
public class PantryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    // Cambiamos el Integer por la relación real
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    @JsonIgnore // Evita que el JSON entre en un bucle infinito al cargar dueños
    private OwnerEntity owner;

    public PantryEntity() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public OwnerEntity getOwner() { return owner; }
    public void setOwner(OwnerEntity owner) { this.owner = owner; }
}