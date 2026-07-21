package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "type_code", uniqueConstraints = @UniqueConstraint(columnNames = {"libelle", "categorie_id"}))
public class TypeCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String libelle;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "categorie_id", nullable = false)
    @JsonIgnore
    private CategorieCode categorie;

    public Long getId() { return id; }
    public String getLibelle() { return libelle; }
    public CategorieCode getCategorie() { return categorie; }
    public Long getCategorieId() { return categorie == null ? null : categorie.getId(); }
    public void setId(Long id) { this.id = id; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public void setCategorie(CategorieCode categorie) { this.categorie = categorie; }
}
