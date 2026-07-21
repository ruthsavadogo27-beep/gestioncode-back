package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Agent;
import com.dgsi.gestioncode.model.Role;

public class AgentResponse {

    private Long id;
    private String nom;
    private String prenom;
    private String matricule;
    private String fonction;
    private Role role;
    private String email;
    private Long directionId;
    private String directionDenomination;
    private Long structureId;
    private String structureDenomination;

    public AgentResponse(Agent agent) {
        this.id = agent.getId();
        this.nom = agent.getNom();
        this.prenom = agent.getPrenom();
        this.email = agent.getEmail();
        this.matricule = agent.getMatricule();
        this.fonction = agent.getFonction();
        this.role = agent.getRole();
        if (agent.getDirection() != null) {
            this.directionId = agent.getDirection().getId();
            this.directionDenomination = agent.getDirection().getDenomination();
            if (agent.getDirection().getStructure() != null) {
                this.structureId = agent.getDirection().getStructure().getId();
                this.structureDenomination = agent.getDirection().getStructure().getDenomination();
            }
        }
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getMatricule() { return matricule; }
    public String getFonction() { return fonction; }
    public Role getRole() { return role; }
    public String getEmail() { return email; }
    public Long getDirectionId() { return directionId; }
    public String getDirectionDenomination() { return directionDenomination; }
    public Long getStructureId() { return structureId; }
    public String getStructureDenomination() { return structureDenomination; }
}
