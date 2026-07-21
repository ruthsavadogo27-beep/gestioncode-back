package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Demande;
import java.time.LocalDate;
import java.util.List;

public class DemandeResponse {

    private Long id;
    private String numeroDemande;
    private LocalDate dateSoumission;
    private String objetDemande;
    private String typeDemande;
    private String typeCode;
    private String motifDemande;
    private String categorieDemande;
    private LocalDate echeanceDemande;
    private String instructionDemande;
    private String codeADesactiver;
    private String codeAReactiver;
    private String statut;

    private Long agentId;
    private String agentNom;
    private String agentPrenom;
    private String agentMatricule;
    private String agentFonction;
    private String agentEmail;

    private Long directionId;
    private String directionDenomination;
    private Long structureId;
    private String structureDenomination;
    private Long ministereId;
    private String ministereDenomination;

    private String modeDemande;
    private List<BeneficiaireDTO> beneficiaires;
    private boolean lettreGeneree;

    public DemandeResponse(Demande demande) {
        this.id = demande.getId();
        this.numeroDemande = demande.getNumeroDemande();
        this.dateSoumission = demande.getDateSoumission();
        this.objetDemande = demande.getObjetDemande();
        this.typeDemande = demande.getTypeDemande();
        this.typeCode = demande.getTypeCode();
        this.motifDemande = demande.getMotifDemande();
        this.categorieDemande = demande.getCategorieDemande();
        this.echeanceDemande = demande.getEcheanceDemande();
        this.instructionDemande = demande.getInstructionDemande();
        this.codeADesactiver = demande.getCodeADesactiver();
        this.codeAReactiver = demande.getCodeAReactiver();

        this.statut = demande.getStatut() != null
                ? demande.getStatut().name()
                : null;

        if (demande.getAgent() != null) {
            this.agentId = demande.getAgent().getId();
            this.agentNom = demande.getAgent().getNom();
            this.agentPrenom = demande.getAgent().getPrenom();
            this.agentMatricule = demande.getAgent().getMatricule();
            this.agentFonction = demande.getAgent().getFonction();
            this.agentEmail = demande.getAgent().getEmail();

            if (demande.getAgent().getDirection() != null) {
                this.directionId = demande.getAgent().getDirection().getId();
                this.directionDenomination = demande.getAgent().getDirection().getDenomination();

                if (demande.getAgent().getDirection().getStructure() != null) {
                    this.structureId = demande.getAgent().getDirection().getStructure().getId();
                    this.structureDenomination = demande.getAgent().getDirection().getStructure().getDenomination();

                    if (demande.getAgent().getDirection().getStructure().getMinistere() != null) {
                        this.ministereId = demande.getAgent().getDirection().getStructure().getMinistere().getId();
                        this.ministereDenomination = demande.getAgent().getDirection().getStructure().getMinistere().getDenomination();
                    }
                }
            }
        }

        if (demande.getBeneficiaires() != null && !demande.getBeneficiaires().isEmpty()) {
            this.beneficiaires = demande.getBeneficiaires().stream().map(b -> {
                BeneficiaireDTO dto = new BeneficiaireDTO();
                dto.setId(b.getId());
                dto.setNom(b.getNom());
                dto.setPrenom(b.getPrenom());
                dto.setMatricule(b.getMatricule());
                dto.setEmail(b.getEmail());
                dto.setCategorieDemande(b.getCategorieDemande());
                dto.setTypeCode(b.getTypeCode());
                dto.setTypeDemande(b.getTypeDemande());
                dto.setCodeADesactiver(b.getCodeADesactiver());
                dto.setCodeAReactiver(b.getCodeAReactiver());
                return dto;
            }).toList();
            this.modeDemande = this.beneficiaires.size() > 1 ? "MULTIPLE" : "INDIVIDUEL";
        } else {
            this.beneficiaires = List.of();
            this.modeDemande = "INDIVIDUEL";
        }
    }

    public Long getId() { return id; }
    public String getNumeroDemande() { return numeroDemande; }
    public LocalDate getDateSoumission() { return dateSoumission; }
    public String getObjetDemande() { return objetDemande; }
    public String getTypeDemande() { return typeDemande; }
    public String getTypeCode() { return typeCode; }
    public String getMotifDemande() { return motifDemande; }
    public String getCategorieDemande() { return categorieDemande; }
    public LocalDate getEcheanceDemande() { return echeanceDemande; }
    public String getInstructionDemande() { return instructionDemande; }
    public String getCodeADesactiver() { return codeADesactiver; }
    public String getCodeAReactiver() { return codeAReactiver; }
    public String getStatut() { return statut; }

    public Long getAgentId() { return agentId; }
    public String getAgentNom() { return agentNom; }
    public String getAgentPrenom() { return agentPrenom; }
    public String getAgentMatricule() { return agentMatricule; }
    public String getAgentFonction() { return agentFonction; }
    public String getAgentEmail() { return agentEmail; }
    public Long getDirectionId() { return directionId; }
    public String getDirectionDenomination() { return directionDenomination; }
    public Long getStructureId() { return structureId; }
    public String getStructureDenomination() { return structureDenomination; }
    public Long getMinistereId() { return ministereId; }
    public String getMinistereDenomination() { return ministereDenomination; }
    public String getModeDemande() { return modeDemande; }
    public List<BeneficiaireDTO> getBeneficiaires() { return beneficiaires; }
    public boolean isLettreGeneree() { return lettreGeneree; }
    public void setLettreGeneree(boolean lettreGeneree) { this.lettreGeneree = lettreGeneree; }
}
