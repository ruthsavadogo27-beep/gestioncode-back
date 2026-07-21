package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "direction")
public class Direction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String denomination;
    private String sigle;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "structure_id")
    @JsonIgnoreProperties("directions")
    private Structure structure;

    @OneToMany(mappedBy = "direction", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Agent> agents;

    public Direction() {}

    public Long getId() { return id; }
    public String getDenomination() { return denomination; }
    public String getSigle() { return sigle; }
    public Structure getStructure() { return structure; }
    public List<Agent> getAgents() { return agents; }

    public void setId(Long id) { this.id = id; }
    public void setDenomination(String denomination) { this.denomination = denomination; }
    public void setSigle(String sigle) { this.sigle = sigle; }
    public void setStructure(Structure structure) { this.structure = structure; }
    public void setAgents(List<Agent> agents) { this.agents = agents; }
}
