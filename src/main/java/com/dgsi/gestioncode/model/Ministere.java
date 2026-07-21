package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "ministere")
public class Ministere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String denomination;
    private String sigle;

    @OneToMany(mappedBy = "ministere", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties({"ministere", "agent"})
    private List<Structure> structures;

    public Ministere() {}
    public Ministere(Long id, String denomination, String sigle)
    {
        this.id = id;
        this.denomination= denomination;
        this.sigle = sigle;
    }

    public Long getId(){return id;}
    public String getDenomination(){return denomination;}
    public String getSigle(){return sigle;}
    public List<Structure> getStructures() { return structures; }

    public void setId(Long id) { this.id = id; }
    public void setNom(String denomination) { this.denomination = denomination; }
    public void setPrenom(String sigle) { this.sigle = sigle; }
    public void setStructures(List<Structure> structures) { this.structures = structures; }
}
