package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "code")
public class Code {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String valeurCode;

    private String libelleCode;
    private String profilCode;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDesactivation;
    private String etatCode;

    // Bénéficiaire concerné par ce code (null si la demande ne concerne qu'un seul utilisateur, l'agent demandeur lui-même)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "beneficiaire_id")
    @JsonIgnoreProperties({"demande"})
    private Beneficiaire beneficiaire;

    public Code() {}

    public Long getId() { return id; }
    public String getValeurCode() { return valeurCode; }
    public String getLibelleCode() { return libelleCode; }
    public String getProfilCode() { return profilCode; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public LocalDateTime getDateDesactivation() { return dateDesactivation; }
    public String getEtatCode() { return etatCode; }
    public Beneficiaire getBeneficiaire() { return beneficiaire; }

    public void setId(Long id) { this.id = id; }
    public void setValeurCode(String valeurCode) { this.valeurCode = valeurCode; }
    public void setLibelleCode(String libelleCode) { this.libelleCode = libelleCode; }
    public void setProfilCode(String profilCode) { this.profilCode = profilCode; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    public void setDateDesactivation(LocalDateTime dateDesactivation) { this.dateDesactivation = dateDesactivation; }
    public void setEtatCode(String etatCode) { this.etatCode = etatCode; }
    public void setBeneficiaire(Beneficiaire beneficiaire) { this.beneficiaire = beneficiaire; }

}