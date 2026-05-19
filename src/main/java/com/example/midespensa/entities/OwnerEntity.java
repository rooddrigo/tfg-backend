package com.example.midespensa.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "owner")
public class OwnerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_name", unique = true, nullable = false)
    private String userName;

    private String name;
    private String surname;
    private String password;

    @Column(name = "creation_date")
    private LocalDate creationDate;

    // Busca esta parte en tu OwnerEntity y cámbiala por esto:
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<PantryEntity> pantries;

    public OwnerEntity() {}

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }
    public List<PantryEntity> getPantries() { return pantries; }
    public void setPantries(List<PantryEntity> pantries) { this.pantries = pantries; }
}