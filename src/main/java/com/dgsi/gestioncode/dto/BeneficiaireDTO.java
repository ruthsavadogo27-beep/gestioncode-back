package com.dgsi.gestioncode.dto;

public class BeneficiaireDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String matricule;
    private String email;
    private String categorieDemande;
    private String typeCode;
    private String typeDemande;
    private String codeADesactiver;
    private String codeAReactiver;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCategorieDemande() { return categorieDemande; }
    public void setCategorieDemande(String categorieDemande) { this.categorieDemande = categorieDemande; }
    public String getTypeCode() { return typeCode; }
    public void setTypeCode(String typeCode) { this.typeCode = typeCode; }
    public String getTypeDemande() { return typeDemande; }
    public void setTypeDemande(String typeDemande) { this.typeDemande = typeDemande; }
    public String getCodeADesactiver() { return codeADesactiver; }
    public void setCodeADesactiver(String codeADesactiver) { this.codeADesactiver = codeADesactiver; }
    public String getCodeAReactiver() { return codeAReactiver; }
    public void setCodeAReactiver(String codeAReactiver) { this.codeAReactiver = codeAReactiver; }
}
