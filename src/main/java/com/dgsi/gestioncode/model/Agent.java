package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "agent")
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String matricule;
    private String fonction;
    private String motDePasse;
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "direction_id")
    @JsonIgnoreProperties("agents")
    private Direction direction;

    @OneToMany(mappedBy = "agent", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("agent")
    private List<Demande> demande;

    @OneToMany(mappedBy = "destinataire", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("destinataire")
    private List<Notification> notification;

    public Agent() {}
    public Agent(Long id, String nom, String prenom, String matricule, String fonction, String motDePasse, String email, Role role)
    {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.matricule = matricule;
        this.fonction = fonction;
        this.motDePasse = motDePasse;
        this.email = email;
        this.role = role;
    }

    public Long getId(){return id;}
    public String getNom(){return nom;}
    public String getPrenom(){return prenom;}
    public String getMatricule(){return matricule;}
    public String getFonction(){return fonction;}
    public String getMotDePasse(){return motDePasse;}
    public String getEmail(){return email;}
    public Direction getDirection() { return direction; }

    public List<Demande> getDemande() { return demande; }
    public List<Notification> getNotification() { return notification; }
    public Role getRole() {return role; }

    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public void setFonction(String fonction) { this.fonction = fonction; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public void setEmail(String email) { this.email = email; }
    public void setDirection(Direction direction) { this.direction = direction; }
    public void setDemande(List<Demande> demande) { this.demande = demande; }
    public void setNotification(List<Notification> notification) { this.notification = notification; }
    public void setRole(Role role) {this.role = role;}
}