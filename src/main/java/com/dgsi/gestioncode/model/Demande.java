package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "demande")
public class Demande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private StatutDemande statut;
    @Column(unique = true, length = 32)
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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "agent_id")
    @JsonIgnoreProperties("demande")
    private Agent agent;

    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("demande")
    private List<Historique> historique;

    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("demande")
    private List<Bordereau> bordereau;

    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("demande")
    private List<Lettre> lettre;

    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("demande")
    private List<Notification> notification;

    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonIgnoreProperties("demande")
    private List<Beneficiaire> beneficiaires;

    @ManyToMany
    @JoinTable(
            name = "demande_codes",
            joinColumns = @JoinColumn(name = "demande_id"),
            inverseJoinColumns = @JoinColumn(name = "code_id")
    )


    private List<Code> codes;

    public Demande() {}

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
    public Agent getAgent() { return agent; }
    public List<Historique> getHistorique() { return historique; }
    public List<Bordereau> getBordereau() { return bordereau; }
    public List<Lettre> getLettre() { return lettre; }
    public List<Notification> getNotification() { return notification; }
    public List<Code> getCodes() { return codes; }
    public List<Beneficiaire> getBeneficiaires() { return beneficiaires; }
    public StatutDemande getStatut() { return statut; }

    public void setId(Long id) { this.id = id; }
    public void setNumeroDemande(String numeroDemande) { this.numeroDemande = numeroDemande; }
    public void setDateSoumission(LocalDate dateSoumission) { this.dateSoumission = dateSoumission; }
    public void setObjetDemande(String objetDemande) { this.objetDemande = objetDemande; }
    public void setTypeDemande(String typeDemande) { this.typeDemande = typeDemande; }
    public void setTypeCode(String typeCode) { this.typeCode = typeCode; }
    public void setMotifDemande(String motifDemande) { this.motifDemande = motifDemande; }
    public void setCategorieDemande(String categorieDemande) { this.categorieDemande = categorieDemande; }
    public void setEcheanceDemande(LocalDate echeanceDemande) { this.echeanceDemande = echeanceDemande; }
    public void setInstructionDemande(String instructionDemande) { this.instructionDemande = instructionDemande; }
    public void setCodeADesactiver(String codeADesactiver) { this.codeADesactiver = codeADesactiver; }
    public void setCodeAReactiver(String codeAReactiver) { this.codeAReactiver = codeAReactiver; }
    public void setAgent(Agent agent) { this.agent = agent; }
    public void setHistorique(List<Historique> historique) { this.historique = historique; }
    public void setBordereau(List<Bordereau> bordereau) { this.bordereau = bordereau; }
    public void setLettre(List<Lettre> lettre) { this.lettre = lettre; }
    public void setNotification(List<Notification> notification) { this.notification = notification; }
    public void setCodes(List<Code> codes) { this.codes = codes; }
    public void setBeneficiaires(List<Beneficiaire> beneficiaires) { this.beneficiaires = beneficiaires; }
    public void setStatut(StatutDemande statut) { this.statut = statut; }

}
