package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lettre")
public class Lettre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numéroLettre;
    private String reference;
    private String objet;
    private String contenu;
    private LocalDateTime dateEmission;

    @Column(unique = true, length = 48)
    private String codeVerification;



    @ManyToMany
    @JoinTable(
            name = "lettre_codes",
            joinColumns = @JoinColumn(name = "lettre_id"),
            inverseJoinColumns = @JoinColumn(name = "code_id")
    )
    private List<Code> codes;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "demande_id")
    @JsonIgnoreProperties("lettre")
    private Demande demande;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "agent_id")
    @JsonIgnoreProperties("lettre")
    private Agent agent;

    public Lettre() {}

    public Long getId() { return id; }
    public String getNumeroLettre() { return numéroLettre; }
    public String getReference() { return reference; }
    public String getObjet() { return objet; }
    public String getContenu() { return contenu; }
    public LocalDateTime getDateEmission() { return dateEmission; }
    public String getCodeVerification() { return codeVerification; }
    public List<Code> getCodes() { return codes; }
    public Demande getDemande() { return demande; }
    public Agent getAgent() { return agent; }

    public void setId(Long id) { this.id = id; }
    public void setNumeroLettre(String numeroLettre) { this.numéroLettre = numéroLettre; }
    public void setReference(String reference) { this.reference = reference; }
    public void setObjet(String objet) { this.objet = objet; }
    public void setContenu(String contenu) { this.contenu = contenu; }
    public void setDateEmission(LocalDateTime dateEmission) { this.dateEmission = dateEmission; }
    public void setCodeVerification(String codeVerification) { this.codeVerification = codeVerification; }
    public void setCodes(List<Code> codes) { this.codes = codes; }
    public void setDemande(Demande demande) { this.demande = demande; }
    public void setAgent(Agent agent) { this.agent = agent; }
}
