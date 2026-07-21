package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Notification;

import java.time.LocalDateTime;

public class NotificationResponse {

    private Long id;
    private String message;
    private String motifRejet;
    private LocalDateTime dateEnvoi;
    private Boolean lue;
    private String statutConcerne;

    private Long demandeId;
    private String demandeNumero;
    private String demandeObjet;

    private Long destinataireId;

    public NotificationResponse(Notification n) {
        this.id = n.getId();
        this.message = n.getMessage();
        this.motifRejet = n.getMotifRejet();
        this.dateEnvoi = n.getDateEnvoi();
        this.lue = n.getLue();
        this.statutConcerne = n.getStatutConcerne() != null ? n.getStatutConcerne().name() : null;

        if (n.getDemande() != null) {
            this.demandeId = n.getDemande().getId();
            this.demandeNumero = n.getDemande().getNumeroDemande();
            this.demandeObjet = n.getDemande().getObjetDemande();
        }

        if (n.getDestinataire() != null) {
            this.destinataireId = n.getDestinataire().getId();
        }
    }

    public Long getId() { return id; }
    public String getMessage() { return message; }
    public String getMotifRejet() { return motifRejet; }
    public LocalDateTime getDateEnvoi() { return dateEnvoi; }
    public Boolean getLue() { return lue; }
    public String getStatutConcerne() { return statutConcerne; }
    public Long getDemandeId() { return demandeId; }
    public String getDemandeNumero() { return demandeNumero; }
    public String getDemandeObjet() { return demandeObjet; }
    public Long getDestinataireId() { return destinataireId; }
}
