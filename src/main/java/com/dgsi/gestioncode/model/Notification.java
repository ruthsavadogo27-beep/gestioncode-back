package com.dgsi.gestioncode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notification")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;
    private String motifRejet;
    private LocalDateTime dateEnvoi;
    private Boolean lue;

    @Enumerated(EnumType.STRING)
    private StatutDemande statutConcerne;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "demande_id")
    @JsonIgnoreProperties("notification")
    private Demande demande;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "destinataire_id")
    @JsonIgnoreProperties("notification")
    private Agent destinataire;

    public Notification() {}

    public Long getId() { return id; }
    public String getMessage() { return message; }
    public String getMotifRejet() { return motifRejet; }
    public LocalDateTime getDateEnvoi() { return dateEnvoi; }
    public Boolean getLue() { return lue; }
    public StatutDemande getStatutConcerne() { return statutConcerne; }
    public Demande getDemande() { return demande; }
    public Agent getDestinataire() { return destinataire; }

    public void setId(Long id) { this.id = id; }
    public void setMessage(String message) { this.message = message; }
    public void setMotifRejet(String motifRejet) { this.motifRejet = motifRejet; }
    public void setDateEnvoi(LocalDateTime dateEnvoi) { this.dateEnvoi = dateEnvoi; }
    public void setLue(Boolean lue) { this.lue = lue; }
    public void setStatutConcerne(StatutDemande statutConcerne) { this.statutConcerne = statutConcerne; }
    public void setDemande(Demande demande) { this.demande = demande; }
    public void setDestinataire(Agent destinataire) { this.destinataire = destinataire; }


}
