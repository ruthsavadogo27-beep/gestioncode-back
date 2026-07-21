package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "beneficiaire")
public class Beneficiaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "demande_id")
    @JsonIgnoreProperties("beneficiaires")
    private Demande demande;

    public Beneficiaire() {}

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getMatricule() { return matricule; }
    public String getEmail() { return email; }
    public String getCategorieDemande() { return categorieDemande; }
    public String getTypeCode() { return typeCode; }
    public String getTypeDemande() { return typeDemande; }
    public String getCodeADesactiver() { return codeADesactiver; }
    public String getCodeAReactiver() { return codeAReactiver; }
    public Demande getDemande() { return demande; }

    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public void setEmail(String email) { this.email = email; }
    public void setCategorieDemande(String categorieDemande) { this.categorieDemande = categorieDemande; }
    public void setTypeCode(String typeCode) { this.typeCode = typeCode; }
    public void setTypeDemande(String typeDemande) { this.typeDemande = typeDemande; }
    public void setCodeADesactiver(String codeADesactiver) { this.codeADesactiver = codeADesactiver; }
    public void setCodeAReactiver(String codeAReactiver) { this.codeAReactiver = codeAReactiver; }
    public void setDemande(Demande demande) { this.demande = demande; }
}
