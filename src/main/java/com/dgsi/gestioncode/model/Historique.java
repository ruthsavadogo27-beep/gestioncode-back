package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "historique")
public class Historique {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

    private String action;
    private String commentaire;
    private LocalDateTime dateAction;

    @Enumerated(EnumType.STRING)
    private StatutDemande ancienStatut;

    @Enumerated(EnumType.STRING)
    private StatutDemande nouveauStatut;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "demande_id")
    @JsonIgnoreProperties("historiques")
    private Demande demande;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "agent_id")
    @JsonIgnoreProperties("historiques")
    private Agent agent;

    public Historique() {}

    public Long getId() { return id; }
    public String getAction() { return action; }
    public String getCommentaire() { return commentaire; }
    public LocalDateTime getDateAction() { return dateAction; }
    public StatutDemande getAncienStatut() { return ancienStatut; }
    public StatutDemande getNouveauStatut() { return nouveauStatut; }
    public Demande getDemande() { return demande; }
    public Agent getAgent() { return agent; }

    public void setId(Long id) { this.id = id; }
    public void setAction(String action) { this.action = action; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
    public void setDateAction(LocalDateTime dateAction) { this.dateAction = dateAction; }
    public void setAncienStatut(StatutDemande ancienStatut) { this.ancienStatut = ancienStatut; }
    public void setNouveauStatut(StatutDemande nouveauStatut) { this.nouveauStatut = nouveauStatut; }
    public void setDemande(Demande demande) { this.demande = demande; }
    public void setAgent(Agent agent) { this.agent = agent; }


}
