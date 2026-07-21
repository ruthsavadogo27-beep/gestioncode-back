package com.dgsi.gestioncode.dto;

import com.dgsi.gestioncode.model.Lettre;
import java.time.LocalDateTime;

public class VerificationLettreResponse {
    private final boolean valide = true;
    private final String codeVerification;
    private final String numeroLettre;
    private final String reference;
    private final String numeroDemande;
    private final String objet;
    private final LocalDateTime dateEmission;
    private final String structureDemanderesse;

    public VerificationLettreResponse(Lettre lettre) {
        this.codeVerification = lettre.getCodeVerification();
        this.numeroLettre = lettre.getNumeroLettre();
        this.reference = lettre.getReference();
        this.objet = lettre.getObjet();
        this.dateEmission = lettre.getDateEmission();
        this.numeroDemande = lettre.getDemande() == null ? null : lettre.getDemande().getNumeroDemande();
        this.structureDemanderesse = lettre.getDemande() == null
                || lettre.getDemande().getAgent() == null
                || lettre.getDemande().getAgent().getDirection() == null
                || lettre.getDemande().getAgent().getDirection().getStructure() == null
                ? null
                : lettre.getDemande().getAgent().getDirection().getStructure().getDenomination();
    }

    public boolean isValide() { return valide; }
    public String getCodeVerification() { return codeVerification; }
    public String getNumeroLettre() { return numeroLettre; }
    public String getReference() { return reference; }
    public String getNumeroDemande() { return numeroDemande; }
    public String getObjet() { return objet; }
    public LocalDateTime getDateEmission() { return dateEmission; }
    public String getStructureDemanderesse() { return structureDemanderesse; }
}
