package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "structure")
public class Structure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String denomination;
    private String sigle;
    private String region;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ministere_id")
    @JsonIgnoreProperties("structures")
    private Ministere ministere;

    @OneToMany(mappedBy = "structure", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("structure")
    private List<Direction> directions;

    public Structure() {}

    public Long getId() { return id; }
    public String getDenomination() { return denomination; }
    public String getSigle() { return sigle; }
    public String getRegion() { return region; }
    public Ministere getMinistere() { return ministere; }
    public List<Direction> getDirections() { return directions; }

    public void setId(Long id) { this.id = id; }
    public void setDenomination(String denomination) { this.denomination = denomination; }
    public void setSigle(String sigle) { this.sigle = sigle; }
    public void setRegion(String region) { this.region = region; }
    public void setMinistere(Ministere ministere) { this.ministere = ministere; }
    public void setDirections(List<Direction> directions) { this.directions = directions; }
}
