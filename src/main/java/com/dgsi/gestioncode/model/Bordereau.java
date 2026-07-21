package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "bordereau")
public class Bordereau {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numero;
    private String type;       // ex: TRANSMISSION, RETOUR, ARCHIVAGE
    private LocalDate dateCreation;
    private String contenu;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "demande_id")
    @JsonIgnoreProperties("bordereau")
    private Demande demande;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "agent_id")  // l'agent qui a créé le bordereau (secretaire)
    @JsonIgnoreProperties("bordereau")
    private Agent agent;

    public Bordereau() {}

    public Long getId() { return id; }
    public String getNumero() { return numero; }
    public String getType() { return type; }
    public LocalDate getDateCreation() { return dateCreation; }
    public String getContenu() { return contenu; }
    public Demande getDemande() { return demande; }
    public Agent getAgent() { return agent; }

    public void setId(Long id) { this.id = id; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setType(String type) { this.type = type; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }
    public void setContenu(String contenu) { this.contenu = contenu; }
    public void setDemande(Demande demande) { this.demande = demande; }
    public void setAgent(Agent agent) { this.agent = agent; }
}

