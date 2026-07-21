package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.Agent;
import com.dgsi.gestioncode.model.Bordereau;
import com.dgsi.gestioncode.model.Demande;
import com.dgsi.gestioncode.repository.BordereauRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BordereauService {

    private final BordereauRepository bordereauRepository;

    public BordereauService(BordereauRepository bordereauRepository) {
        this.bordereauRepository = bordereauRepository;
    }

    public Bordereau creerBordereauSoumission(Demande demande) {
        Agent agent = demande.getAgent();

        Bordereau bordereau = new Bordereau();
        bordereau.setNumero("BOR-SOUMISSION-" + demande.getNumeroDemande());
        bordereau.setType("SOUMISSION");
        bordereau.setDateCreation(LocalDate.now());
        bordereau.setContenu("Bordereau de soumission de la demande " + demande.getNumeroDemande());
        bordereau.setDemande(demande);
        bordereau.setAgent(agent);

        return bordereauRepository.save(bordereau);
    }

    public Bordereau creerBordereauReception(Demande demande, Agent agent) {
        Bordereau bordereau = new Bordereau();
        bordereau.setNumero("BOR-RECEPTION-" + demande.getNumeroDemande());
        bordereau.setType("RECEPTION");
        bordereau.setDateCreation(LocalDate.now());
        bordereau.setContenu("Bordereau de réception de la lettre pour la demande " + demande.getNumeroDemande());
        bordereau.setDemande(demande);
        bordereau.setAgent(agent);

        return bordereauRepository.save(bordereau);
    }

    public Bordereau getBordereauParDemandeEtType(Long demandeId, String type) {
        List<Bordereau> bordereaux = bordereauRepository.findByDemandeId(demandeId);
        return bordereaux.stream()
                .filter(b -> type.equals(b.getType()))
                .reduce((first, second) -> second)
                .orElseThrow(() -> new RuntimeException("Aucun bordereau de type " + type + " trouvé pour cette demande"));
    }
}
