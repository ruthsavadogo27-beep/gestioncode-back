package com.dgsi.gestioncode.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categorie_code", uniqueConstraints = @UniqueConstraint(columnNames = "libelle"))
public class CategorieCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String libelle;

    public Long getId() { return id; }
    public String getLibelle() { return libelle; }
    public void setId(Long id) { this.id = id; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
}
