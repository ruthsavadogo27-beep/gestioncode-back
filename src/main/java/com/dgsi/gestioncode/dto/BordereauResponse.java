package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Bordereau;
import java.time.LocalDate;
import java.util.List;

public class BordereauResponse {

    private Long id;
    private String numero;
    private String type;
    private LocalDate dateCreation;

    private Long demandeId;
    private String numeroDemande;
    private String objetDemande;
    private String typeDemande;
    private String typeCode;
    private String categorieDemande;
    private String motifDemande;
    private String instructionDemande;
    private LocalDate dateSoumission;
    private String codeADesactiver;
    private String codeAReactiver;

    private String agentNom;
    private String agentPrenom;
    private String agentMatricule;
    private String agentFonction;
    private String directionDenomination;
    private String structureDenomination;
    private String ministereDenomination;
    private List<BeneficiaireDTO> beneficiaires;

    public BordereauResponse(Bordereau bordereau) {
        this.id = bordereau.getId();
        this.numero = bordereau.getNumero();
        this.type = bordereau.getType();
        this.dateCreation = bordereau.getDateCreation();

        if (bordereau.getDemande() != null) {
            this.demandeId = bordereau.getDemande().getId();
            this.numeroDemande = bordereau.getDemande().getNumeroDemande();
            this.objetDemande = bordereau.getDemande().getObjetDemande();
            this.typeDemande = bordereau.getDemande().getTypeDemande();
            this.typeCode = bordereau.getDemande().getTypeCode();
            this.categorieDemande = bordereau.getDemande().getCategorieDemande();
            this.motifDemande = bordereau.getDemande().getMotifDemande();
            this.instructionDemande = bordereau.getDemande().getInstructionDemande();
            this.dateSoumission = bordereau.getDemande().getDateSoumission();
            this.codeADesactiver = bordereau.getDemande().getCodeADesactiver();
            this.codeAReactiver = bordereau.getDemande().getCodeAReactiver();
            if (bordereau.getDemande().getBeneficiaires() == null) {
                this.beneficiaires = List.of();
            } else {
                this.beneficiaires = bordereau.getDemande().getBeneficiaires().stream().map(beneficiaire -> {
                    BeneficiaireDTO dto = new BeneficiaireDTO();
                    dto.setId(beneficiaire.getId());
                    dto.setNom(beneficiaire.getNom());
                    dto.setPrenom(beneficiaire.getPrenom());
                    dto.setMatricule(beneficiaire.getMatricule());
                    dto.setEmail(beneficiaire.getEmail());
                    dto.setTypeCode(beneficiaire.getTypeCode());
                    dto.setTypeDemande(beneficiaire.getTypeDemande());
                    dto.setCodeADesactiver(beneficiaire.getCodeADesactiver());
                    dto.setCodeAReactiver(beneficiaire.getCodeAReactiver());
                    return dto;
                }).toList();
            }
        }

        if (bordereau.getAgent() != null) {
            this.agentNom = bordereau.getAgent().getNom();
            this.agentPrenom = bordereau.getAgent().getPrenom();
            this.agentMatricule = bordereau.getAgent().getMatricule();
            this.agentFonction = bordereau.getAgent().getFonction();

            if (bordereau.getAgent().getDirection() != null) {
                this.directionDenomination = bordereau.getAgent().getDirection().getDenomination();
                if (bordereau.getAgent().getDirection().getStructure() != null) {
                    this.structureDenomination = bordereau.getAgent().getDirection().getStructure().getDenomination();
                    if (bordereau.getAgent().getDirection().getStructure().getMinistere() != null) {
                        this.ministereDenomination = bordereau.getAgent().getDirection().getStructure().getMinistere().getDenomination();
                    }
                }
            }
        }
    }

    public Long getId() { return id; }
    public String getNumero() { return numero; }
    public String getType() { return type; }
    public LocalDate getDateCreation() { return dateCreation; }

    public Long getDemandeId() { return demandeId; }
    public String getNumeroDemande() { return numeroDemande; }
    public String getObjetDemande() { return objetDemande; }
    public String getTypeDemande() { return typeDemande; }
    public String getTypeCode() { return typeCode; }
    public String getCategorieDemande() { return categorieDemande; }
    public String getMotifDemande() { return motifDemande; }
    public String getInstructionDemande() { return instructionDemande; }
    public LocalDate getDateSoumission() { return dateSoumission; }
    public String getCodeADesactiver() { return codeADesactiver; }
    public String getCodeAReactiver() { return codeAReactiver; }

    public String getAgentNom() { return agentNom; }
    public String getAgentPrenom() { return agentPrenom; }
    public String getAgentMatricule() { return agentMatricule; }
    public String getAgentFonction() { return agentFonction; }
    public String getDirectionDenomination() { return directionDenomination; }
    public String getStructureDenomination() { return structureDenomination; }
    public String getMinistereDenomination() { return ministereDenomination; }
    public List<BeneficiaireDTO> getBeneficiaires() { return beneficiaires; }
}
