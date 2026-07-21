package com.dgsi.gestioncode.dto;

import java.time.LocalDate;
import java.util.List;

public class SoumettreDemandeDTO {

    private Long agentId;
    private LocalDate dateSoumission;
    private String objetDemande;
    private String typeDemande;
    private String typeCode;
    private String motifDemande;
    private String categorieDemande;
    private LocalDate echeanceDemande;
    private String instructionDemande;
    private String statut;
    private String codeADesactiver;
    private String codeAReactiver;
    private List<BeneficiaireDTO> beneficiaires;

    public List<BeneficiaireDTO> getBeneficiaires() { return beneficiaires; }
    public void setBeneficiaires(List<BeneficiaireDTO> beneficiaires) { this.beneficiaires = beneficiaires; }

    public Long getAgentId() { return agentId; }
    public void setAgentId(Long agentId) { this.agentId = agentId; }

    public LocalDate getDateSoumission() { return dateSoumission; }
    public void setDateSoumission(LocalDate dateSoumission) { this.dateSoumission = dateSoumission; }

    public String getObjetDemande() { return objetDemande; }
    public void setObjetDemande(String objetDemande) { this.objetDemande = objetDemande; }

    public String getTypeDemande() { return typeDemande; }
    public void setTypeDemande(String typeDemande) { this.typeDemande = typeDemande; }

    public String getTypeCode() { return typeCode; }
    public void setTypeCode(String typeCode) { this.typeCode = typeCode; }

    public String getMotifDemande() { return motifDemande; }
    public void setMotifDemande(String motifDemande) { this.motifDemande = motifDemande; }

    public String getCategorieDemande() { return categorieDemande; }
    public void setCategorieDemande(String categorieDemande) { this.categorieDemande = categorieDemande; }

    public LocalDate getEcheanceDemande() { return echeanceDemande; }
    public void setEcheanceDemande(LocalDate echeanceDemande) { this.echeanceDemande = echeanceDemande; }

    public String getInstructionDemande() { return instructionDemande; }
    public void setInstructionDemande(String instructionDemande) { this.instructionDemande = instructionDemande; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public String getCodeADesactiver() { return codeADesactiver; }
    public void setCodeADesactiver(String codeADesactiver) { this.codeADesactiver = codeADesactiver; }
    public String getCodeAReactiver() { return codeAReactiver; }
    public void setCodeAReactiver(String codeAReactiver) { this.codeAReactiver = codeAReactiver; }
}
