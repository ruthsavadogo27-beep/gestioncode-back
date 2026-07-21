package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Historique;

import java.time.LocalDateTime;

public class HistoriqueResponse {

    private Long id;
    private String action;
    private String commentaire;
    private LocalDateTime dateAction;
    private String ancienStatut;
    private String nouveauStatut;

    private Long demandeId;
    private String demandeNumero;
    private String demandeObjet;

    private Long agentId;
    private String agentNom;
    private String agentPrenom;
    private String agentRole;

    public HistoriqueResponse(Historique h) {
        this.id = h.getId();
        this.action = h.getAction();
        this.commentaire = h.getCommentaire();
        this.dateAction = h.getDateAction();
        this.ancienStatut = h.getAncienStatut() != null ? h.getAncienStatut().name() : null;
        this.nouveauStatut = h.getNouveauStatut() != null ? h.getNouveauStatut().name() : null;

        if (h.getDemande() != null) {
            this.demandeId = h.getDemande().getId();
            this.demandeNumero = h.getDemande().getNumeroDemande();
            this.demandeObjet = h.getDemande().getObjetDemande();
        }

        if (h.getAgent() != null) {
            this.agentId = h.getAgent().getId();
            this.agentNom = h.getAgent().getNom();
            this.agentPrenom = h.getAgent().getPrenom();
            this.agentRole = h.getAgent().getRole() != null ? h.getAgent().getRole().name() : null;
        }
    }

    public Long getId() { return id; }
    public String getAction() { return action; }
    public String getCommentaire() { return commentaire; }
    public LocalDateTime getDateAction() { return dateAction; }
    public String getAncienStatut() { return ancienStatut; }
    public String getNouveauStatut() { return nouveauStatut; }
    public Long getDemandeId() { return demandeId; }
    public String getDemandeNumero() { return demandeNumero; }
    public String getDemandeObjet() { return demandeObjet; }
    public Long getAgentId() { return agentId; }
    public String getAgentNom() { return agentNom; }
    public String getAgentPrenom() { return agentPrenom; }
    public String getAgentRole() { return agentRole; }
}
