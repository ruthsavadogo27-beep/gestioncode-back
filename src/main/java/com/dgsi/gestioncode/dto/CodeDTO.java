package com.dgsi.gestioncode.dto;

public class CodeDTO {

    private String valeurCode;
    private String libelleCode;
    private String profilCode;
    private String etatCode;
    private Long beneficiaireId;

    public String getValeurCode() { return valeurCode; }
    public void setValeurCode(String valeurCode) { this.valeurCode = valeurCode; }

    public String getLibelleCode() { return libelleCode; }
    public void setLibelleCode(String libelleCode) { this.libelleCode = libelleCode; }

    public String getProfilCode() { return profilCode; }
    public void setProfilCode(String profilCode) { this.profilCode = profilCode; }

    public String getEtatCode() { return etatCode; }
    public void setEtatCode(String etatCode) { this.etatCode = etatCode; }

    public Long getBeneficiaireId() { return beneficiaireId; }
    public void setBeneficiaireId(Long beneficiaireId) { this.beneficiaireId = beneficiaireId; }

}