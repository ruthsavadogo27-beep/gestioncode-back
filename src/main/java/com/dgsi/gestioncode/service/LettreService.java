package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.*;
import com.dgsi.gestioncode.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class LettreService {

    private final LettreRepository lettreRepository;
    private final DemandeRepository demandeRepository;
    private final AgentRepository agentRepository;
    private final CodeRepository codeRepository;
    private final HistoriqueRepository historiqueRepository;
    private final NotificationRepository notificationRepository;
    private final BordereauService bordereauService;

    public LettreService(LettreRepository lettreRepository,
                         DemandeRepository demandeRepository,
                         AgentRepository agentRepository,
                         CodeRepository codeRepository,
                         HistoriqueRepository historiqueRepository,
                         NotificationRepository notificationRepository,
                         BordereauService bordereauService) {
        this.lettreRepository = lettreRepository;
        this.demandeRepository = demandeRepository;
        this.agentRepository = agentRepository;
        this.codeRepository = codeRepository;
        this.historiqueRepository = historiqueRepository;
        this.notificationRepository = notificationRepository;
        this.bordereauService = bordereauService;
    }

    // Chef de service — crée la lettre avec le ou les codes
    public Lettre insererCodeDansLettre(Long demandeId, Long chefId,
                                        List<Long> codeIds, String reference,
                                        String objet, String contenu) {
        Demande demande = getDemande(demandeId);
        Agent chef = getAgent(chefId);

        if (codeIds == null || codeIds.isEmpty()) {
            throw new RuntimeException("Au moins un code est requis");
        }
        List<Code> codes = codeRepository.findAllById(codeIds);
        if (codes.size() != codeIds.size()) {
            throw new RuntimeException("Un ou plusieurs codes sont introuvables");
        }

        verifierRole(chef, Role.CHEF_DE_SERVICE);

        if (demande.getStatut() != StatutDemande.EN_COURS) {
            throw new RuntimeException("La demande n'est pas en cours de traitement");
        }

        Lettre lettre = new Lettre();
        lettre.setReference(reference);
        lettre.setObjet(objet);
        lettre.setContenu(contenu);
        lettre.setDateEmission(LocalDateTime.now());
        lettre.setCodeVerification(genererCodeVerification());
        lettre.setCodes(codes);
        lettre.setDemande(demande);
        lettre.setAgent(chef);

        Lettre saved = lettreRepository.save(lettre);

        enregistrerHistorique(demande, StatutDemande.EN_COURS, StatutDemande.EN_COURS,
                "Code inséré dans la lettre", "Référence : " + reference, chef);

        notifierValidateurPourVerification(demande);

        return saved;
    }

    // Chef de service — transmet la lettre déjà générée au validateur pour vérification
    public Demande notifierValidateur(Long demandeId, Long chefId) {
        Demande demande = getDemande(demandeId);
        Agent chef = getAgent(chefId);

        verifierRole(chef, Role.CHEF_DE_SERVICE);

        if (demande.getStatut() != StatutDemande.EN_COURS) {
            throw new RuntimeException("La lettre n'a pas encore été générée pour cette demande");
        }

        enregistrerHistorique(demande, StatutDemande.EN_COURS, StatutDemande.EN_COURS,
                "Lettre transmise au validateur pour vérification", null, chef);

        notifierValidateurPourVerification(demande);

        return demande;
    }

    // Validateur — transfère la lettre à l'agent demandeur
    public Lettre transfererLettreAgentDemandeur(Long demandeId, Long validateurId) {
        Demande demande = getDemande(demandeId);
        Agent validateur = getAgent(validateurId);

        verifierRole(validateur, Role.AGENT_VALIDATEUR);

        Lettre lettre = lettreRepository.findByDemandeId(demandeId)
                .orElseThrow(() -> new RuntimeException("Aucune lettre trouvée pour cette demande"));

        StatutDemande ancien = demande.getStatut();
        demande.setStatut(StatutDemande.VALIDEE);
        demandeRepository.save(demande);

        enregistrerHistorique(demande, ancien, StatutDemande.VALIDEE,
                "Lettre transférée à l'agent demandeur", null, validateur);

        Notification n = new Notification();
        n.setDemande(demande);
        n.setDestinataire(demande.getAgent());
        n.setMessage("Votre lettre est disponible, vous pouvez la télécharger.");
        n.setStatutConcerne(StatutDemande.VALIDEE);
        n.setDateEnvoi(LocalDateTime.now());
        n.setLue(false);
        notificationRepository.save(n);

        return lettre;
    }

    // Agent demandeur — télécharge sa lettre et archive
    public Lettre telechargerLettre(Long demandeId, Long agentId) {
        Demande demande = getDemande(demandeId);
        Agent agent = getAgent(agentId);

        if (!demande.getAgent().getId().equals(agentId)) {
            throw new RuntimeException("Cette demande ne vous appartient pas");
        }

        if (demande.getStatut() != StatutDemande.VALIDEE) {
            throw new RuntimeException("La lettre n'est pas encore disponible");
        }

        demande.setStatut(StatutDemande.ARCHIVEE);
        demandeRepository.save(demande);

        enregistrerHistorique(demande, StatutDemande.VALIDEE, StatutDemande.ARCHIVEE,
                "Téléchargement de la lettre — demande archivée", null, agent);

        bordereauService.creerBordereauReception(demande, agent);

        return lettreRepository.findByDemandeId(demandeId)
                .orElseThrow(() -> new RuntimeException("Lettre introuvable"));
    }

    public List<Demande> getDemandesEnCours() {
        return demandeRepository.findByStatut(StatutDemande.EN_COURS);
    }

    public Optional<Lettre> getLettreParDemande(Long demandeId) {
        return lettreRepository.findByDemandeId(demandeId).map(this::assurerCodeVerification);
    }

    public Optional<Lettre> verifierLettre(String codeVerification) {
        if (codeVerification == null || codeVerification.isBlank()) return Optional.empty();
        return lettreRepository.findByCodeVerification(codeVerification.trim().toUpperCase());
    }

    private Lettre assurerCodeVerification(Lettre lettre) {
        if (lettre.getCodeVerification() == null || lettre.getCodeVerification().isBlank()) {
            lettre.setCodeVerification(genererCodeVerification());
            return lettreRepository.save(lettre);
        }
        return lettre;
    }

    private String genererCodeVerification() {
        String code;
        do {
            code = "DGSI-" + UUID.randomUUID().toString().replace("-", "").toUpperCase();
        } while (lettreRepository.findByCodeVerification(code).isPresent());
        return code;
    }

    private Demande getDemande(Long id) {
        return demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));
    }

    private Agent getAgent(Long id) {
        return agentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent introuvable"));
    }

    private void verifierRole(Agent agent, Role roleAttendu) {
        if (agent.getRole() != roleAttendu) {
            throw new RuntimeException("Action non autorisée pour ce rôle");
        }
    }

    private void enregistrerHistorique(Demande demande, StatutDemande ancien,
                                       StatutDemande nouveau, String action,
                                       String commentaire, Agent agent) {
        Historique h = new Historique();
        h.setDemande(demande);
        h.setAncienStatut(ancien);
        h.setNouveauStatut(nouveau);
        h.setAction(action);
        h.setCommentaire(commentaire);
        h.setDateAction(LocalDateTime.now());
        h.setAgent(agent);
        historiqueRepository.save(h);
    }

    private void notifierValidateurPourVerification(Demande demande) {
        List<Agent> validateurs = agentRepository
                .findByRoleAndDirectionStructureId(Role.AGENT_VALIDATEUR,
                        demande.getAgent().getDirection().getStructure().getId());
        for (Agent validateur : validateurs) {
            Notification n = new Notification();
            n.setDemande(demande);
            n.setDestinataire(validateur);
            n.setMessage("La lettre est prête, veuillez vérifier et transférer à l'agent");
            n.setStatutConcerne(StatutDemande.EN_COURS);
            n.setDateEnvoi(LocalDateTime.now());
            n.setLue(false);
            notificationRepository.save(n);
        }
    }
}
