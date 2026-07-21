package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Lettre;
import java.time.LocalDateTime;
import java.util.List;

public class LettreResponse {

    public static class CodeLettreInfo {
        private Long id;
        private String valeurCode;
        private String libelleCode;
        private String profilCode;
        private String etatCode;
        private LocalDateTime dateCreation;
        private LocalDateTime dateDesactivation;
        private Long beneficiaireId;
        private String beneficiaireNom;
        private String beneficiairePrenom;
        private String beneficiaireMatricule;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getValeurCode() { return valeurCode; }
        public void setValeurCode(String valeurCode) { this.valeurCode = valeurCode; }
        public String getLibelleCode() { return libelleCode; }
        public void setLibelleCode(String libelleCode) { this.libelleCode = libelleCode; }
        public String getProfilCode() { return profilCode; }
        public void setProfilCode(String profilCode) { this.profilCode = profilCode; }
        public String getEtatCode() { return etatCode; }
        public void setEtatCode(String etatCode) { this.etatCode = etatCode; }
        public LocalDateTime getDateCreation() { return dateCreation; }
        public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
        public LocalDateTime getDateDesactivation() { return dateDesactivation; }
        public void setDateDesactivation(LocalDateTime dateDesactivation) { this.dateDesactivation = dateDesactivation; }
        public Long getBeneficiaireId() { return beneficiaireId; }
        public void setBeneficiaireId(Long beneficiaireId) { this.beneficiaireId = beneficiaireId; }
        public String getBeneficiaireNom() { return beneficiaireNom; }
        public void setBeneficiaireNom(String beneficiaireNom) { this.beneficiaireNom = beneficiaireNom; }
        public String getBeneficiairePrenom() { return beneficiairePrenom; }
        public void setBeneficiairePrenom(String beneficiairePrenom) { this.beneficiairePrenom = beneficiairePrenom; }
        public String getBeneficiaireMatricule() { return beneficiaireMatricule; }
        public void setBeneficiaireMatricule(String beneficiaireMatricule) { this.beneficiaireMatricule = beneficiaireMatricule; }
    }

    private Long id;
    private String numeroLettre;
    private String reference;
    private String objet;
    private String contenu;
    private LocalDateTime dateEmission;
    private String codeVerification;

    private List<CodeLettreInfo> codes;

    private Long demandeId;
    private String numeroDemande;
    private String demandeObjet;
    private String demandeType;
    private String demandeTypeCode;
    private String demandeCategorie;
    private String demandeMotif;
    private int nombreBeneficiaires;
    private String demandeurNom;
    private String demandeurPrenom;
    private String demandeurMatricule;
    private String demandeurFonction;
    private String demandeurDirection;
    private String demandeurStructure;
    private String demandeurMinistere;

    private Long agentId;
    private String agentNom;
    private String agentPrenom;

    public LettreResponse(Lettre lettre) {
        this.id = lettre.getId();

        this.numeroLettre = lettre.getNumeroLettre();

        this.reference = lettre.getReference();
        this.objet = lettre.getObjet();
        this.contenu = lettre.getContenu();
        this.dateEmission = lettre.getDateEmission();
        this.codeVerification = lettre.getCodeVerification();

        if (lettre.getCodes() != null) {
            this.codes = lettre.getCodes().stream().map(c -> {
                CodeLettreInfo info = new CodeLettreInfo();
                info.setId(c.getId());
                info.setValeurCode(c.getValeurCode());
                info.setLibelleCode(c.getLibelleCode());
                info.setProfilCode(c.getProfilCode());
                info.setEtatCode(c.getEtatCode());
                info.setDateCreation(c.getDateCreation());
                info.setDateDesactivation(c.getDateDesactivation());
                if (c.getBeneficiaire() != null) {
                    info.setBeneficiaireId(c.getBeneficiaire().getId());
                    info.setBeneficiaireNom(c.getBeneficiaire().getNom());
                    info.setBeneficiairePrenom(c.getBeneficiaire().getPrenom());
                    info.setBeneficiaireMatricule(c.getBeneficiaire().getMatricule());
                }
                return info;
            }).toList();
        } else {
            this.codes = List.of();
        }

        if (lettre.getDemande() != null) {
            this.demandeId = lettre.getDemande().getId();
            this.numeroDemande = lettre.getDemande().getNumeroDemande();
            this.demandeObjet = lettre.getDemande().getObjetDemande();
            this.demandeType = lettre.getDemande().getTypeDemande();
            this.demandeTypeCode = lettre.getDemande().getTypeCode();
            this.demandeCategorie = lettre.getDemande().getCategorieDemande();
            this.demandeMotif = lettre.getDemande().getMotifDemande();
            this.nombreBeneficiaires = lettre.getDemande().getBeneficiaires() == null
                    || lettre.getDemande().getBeneficiaires().isEmpty()
                    ? 1 : lettre.getDemande().getBeneficiaires().size();

            if (lettre.getDemande().getAgent() != null) {
                this.demandeurNom = lettre.getDemande().getAgent().getNom();
                this.demandeurPrenom = lettre.getDemande().getAgent().getPrenom();
                this.demandeurMatricule = lettre.getDemande().getAgent().getMatricule();
                this.demandeurFonction = lettre.getDemande().getAgent().getFonction();
                if (lettre.getDemande().getAgent().getDirection() != null) {
                    this.demandeurDirection = lettre.getDemande().getAgent().getDirection().getDenomination();
                    if (lettre.getDemande().getAgent().getDirection().getStructure() != null) {
                        this.demandeurStructure = lettre.getDemande().getAgent().getDirection().getStructure().getDenomination();
                        if (lettre.getDemande().getAgent().getDirection().getStructure().getMinistere() != null) {
                            this.demandeurMinistere = lettre.getDemande().getAgent().getDirection().getStructure().getMinistere().getDenomination();
                        }
                    }
                }
            }
        }

        if (lettre.getAgent() != null) {
            this.agentId = lettre.getAgent().getId();
            this.agentNom = lettre.getAgent().getNom();
            this.agentPrenom = lettre.getAgent().getPrenom();
        }
    }

    public Long getId() { return id; }

    public String getNumeroLettre() { return numeroLettre; }

    public String getReference() { return reference; }

    public String getObjet() { return objet; }

    public String getContenu() { return contenu; }

    public LocalDateTime getDateEmission() { return dateEmission; }
    public String getCodeVerification() { return codeVerification; }

    public List<CodeLettreInfo> getCodes() { return codes; }

    public Long getDemandeId() { return demandeId; }
    public String getNumeroDemande() { return numeroDemande; }

    public String getDemandeObjet() { return demandeObjet; }
    public String getDemandeType() { return demandeType; }
    public String getDemandeTypeCode() { return demandeTypeCode; }
    public String getDemandeCategorie() { return demandeCategorie; }
    public String getDemandeMotif() { return demandeMotif; }
    public int getNombreBeneficiaires() { return nombreBeneficiaires; }
    public String getDemandeurNom() { return demandeurNom; }
    public String getDemandeurPrenom() { return demandeurPrenom; }
    public String getDemandeurMatricule() { return demandeurMatricule; }
    public String getDemandeurFonction() { return demandeurFonction; }
    public String getDemandeurDirection() { return demandeurDirection; }
    public String getDemandeurStructure() { return demandeurStructure; }
    public String getDemandeurMinistere() { return demandeurMinistere; }

    public Long getAgentId() { return agentId; }

    public String getAgentNom() { return agentNom; }

    public String getAgentPrenom() { return agentPrenom; }
}
