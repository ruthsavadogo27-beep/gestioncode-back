package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.*;
import com.dgsi.gestioncode.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class DemandeService {

    private final DemandeRepository demandeRepository;
    private final AgentRepository agentRepository;
    private final HistoriqueRepository historiqueRepository;
    private final NotificationRepository notificationRepository;
    private final BordereauService bordereauService;
    private final CategorieCodeRepository categorieCodeRepository;
    private final TypeCodeRepository typeCodeRepository;
    private final TypeDemandeRepository typeDemandeRepository;

    public DemandeService(DemandeRepository demandeRepository,
                          AgentRepository agentRepository,
                          HistoriqueRepository historiqueRepository,
                          NotificationRepository notificationRepository,
                          BordereauService bordereauService,
                          CategorieCodeRepository categorieCodeRepository,
                          TypeCodeRepository typeCodeRepository,
                          TypeDemandeRepository typeDemandeRepository) {
        this.demandeRepository = demandeRepository;
        this.agentRepository = agentRepository;
        this.historiqueRepository = historiqueRepository;
        this.notificationRepository = notificationRepository;
        this.bordereauService = bordereauService;
        this.categorieCodeRepository = categorieCodeRepository;
        this.typeCodeRepository = typeCodeRepository;
        this.typeDemandeRepository = typeDemandeRepository;
    }

    public Demande soumettreDemande(
            Long agentId,
            LocalDate dateSoumission,
            String objetDemande,
            String typeDemande,
            String typeCode,
            String motifDemande,
            String categorieDemande,
            LocalDate echeanceDemande,
            String instructionDemande,
            String codeADesactiver,
            String codeAReactiver,
            List<Beneficiaire> beneficiaires
    ) {

        validerReferentiels(typeDemande, categorieDemande, typeCode);

        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent introuvable"));

        Demande demande = new Demande();

        demande.setAgent(agent);
        demande.setDateSoumission(dateSoumission);
        demande.setObjetDemande(objetDemande);
        demande.setTypeDemande(typeDemande);
        demande.setTypeCode(typeCode);
        demande.setMotifDemande(motifDemande);
        demande.setCategorieDemande(categorieDemande);
        demande.setEcheanceDemande(echeanceDemande);
        demande.setInstructionDemande(instructionDemande);
        if (codeADesactiver != null) demande.setCodeADesactiver(codeADesactiver);
        if (codeAReactiver != null) demande.setCodeAReactiver(codeAReactiver);

        demande.setStatut(StatutDemande.EN_ATTENTE);

        if (beneficiaires != null) {
            for (Beneficiaire b : beneficiaires) {
                b.setDemande(demande);
            }
            demande.setBeneficiaires(beneficiaires);
        }

        Demande saved = demandeRepository.saveAndFlush(demande);
        saved.setNumeroDemande(String.format("DEM-%d-%06d", LocalDate.now().getYear(), saved.getId()));
        saved = demandeRepository.save(saved);

        bordereauService.creerBordereauSoumission(saved);

        enregistrerHistorique(
                saved,
                null,
                StatutDemande.EN_ATTENTE,
                "Soumission de la demande",
                null,
                agent
        );

        notifierValidateurDirection(saved, agent.getDirection().getStructure());

        return saved;
    }

    public List<Demande> getMesDemandes(Long agentId) {
        return demandeRepository.findByAgentId(agentId);
    }

    public Demande getDemandeParId(Long demandeId) {
        return getDemande(demandeId);
    }

    public Page<Demande> rechercherDemandes(Long agentId, String recherche,
                                             StatutDemande statut, String direction,
                                             int page, int taille, String tri, String ordre) {
        Agent utilisateur = getAgent(agentId);
        Sort.Direction sens = "asc".equalsIgnoreCase(ordre) ? Sort.Direction.ASC : Sort.Direction.DESC;
        String proprieteTri = switch (tri == null ? "date" : tri) {
            case "demande" -> "objetDemande";
            case "ministere" -> "agent.direction.structure.ministere.denomination";
            case "structure" -> "agent.direction.structure.denomination";
            case "direction" -> "agent.direction.denomination";
            case "statut" -> "statut";
            default -> "dateSoumission";
        };
        Pageable pageable = PageRequest.of(Math.max(0, page), Math.min(Math.max(1, taille), 100),
                Sort.by(sens, proprieteTri).and(Sort.by(Sort.Direction.DESC, "id")));

        Specification<Demande> specification = (root, query, cb) -> {
            Join<Object, Object> agentDemande = root.join("agent", JoinType.INNER);
            Join<Object, Object> directionDemande = agentDemande.join("direction", JoinType.LEFT);
            Join<Object, Object> structureDemande = directionDemande.join("structure", JoinType.LEFT);
            Join<Object, Object> ministereDemande = structureDemande.join("ministere", JoinType.LEFT);
            List<Predicate> criteres = new ArrayList<>();

            switch (utilisateur.getRole()) {
                case AGENT_DEMANDEUR -> criteres.add(cb.equal(agentDemande.get("id"), utilisateur.getId()));
                case AGENT_VALIDATEUR -> {
                    if (utilisateur.getDirection() == null || utilisateur.getDirection().getStructure() == null) {
                        criteres.add(cb.disjunction());
                    } else {
                        criteres.add(cb.equal(structureDemande.get("id"),
                                utilisateur.getDirection().getStructure().getId()));
                    }
                }
                case DIRECTEUR -> {
                    if (utilisateur.getDirection() == null) criteres.add(cb.disjunction());
                    else criteres.add(cb.equal(directionDemande.get("id"), utilisateur.getDirection().getId()));
                }
                case CHEF_DE_SERVICE -> {
                    Subquery<Long> lettres = query.subquery(Long.class);
                    Root<Lettre> lettre = lettres.from(Lettre.class);
                    lettres.select(lettre.get("id"));
                    lettres.where(cb.equal(lettre.get("demande").get("id"), root.get("id")));
                    criteres.add(cb.or(
                            root.get("statut").in(StatutDemande.VALIDEE, StatutDemande.EN_COURS),
                            cb.and(cb.equal(root.get("statut"), StatutDemande.ARCHIVEE), cb.exists(lettres))
                    ));
                }
                case DIRECTEUR_GENERAL, ADMINISTRATEUR -> { }
                default -> criteres.add(cb.disjunction());
            }

            if (statut != null) criteres.add(cb.equal(root.get("statut"), statut));
            if (direction != null && !direction.isBlank()) {
                criteres.add(cb.like(cb.lower(directionDemande.get("denomination")),
                        "%" + direction.trim().toLowerCase() + "%"));
            }
            if (recherche != null && !recherche.isBlank()) {
                String motif = "%" + recherche.trim().toLowerCase() + "%";
                criteres.add(cb.or(
                        cb.like(cb.lower(root.get("numeroDemande")), motif),
                        cb.like(cb.lower(root.get("objetDemande")), motif),
                        cb.like(cb.lower(agentDemande.get("nom")), motif),
                        cb.like(cb.lower(agentDemande.get("prenom")), motif),
                        cb.like(cb.lower(directionDemande.get("denomination")), motif),
                        cb.like(cb.lower(structureDemande.get("denomination")), motif),
                        cb.like(cb.lower(ministereDemande.get("denomination")), motif),
                        cb.like(cb.lower(root.get("statut").as(String.class)), motif),
                        cb.like(cb.function("to_char", String.class,
                                root.get("dateSoumission"), cb.literal("DD/MM/YYYY")), motif)
                ));
            }
            return cb.and(criteres.toArray(Predicate[]::new));
        };
        return demandeRepository.findAll(specification, pageable);
    }

    public Demande modifierDemande(Long demandeId, Long agentId, String objetDemande,
                                   String typeDemande, String typeCode, String motifDemande,
                                   String categorieDemande, LocalDate echeanceDemande,
                                   String instructionDemande, String codeADesactiver,
                                   String codeAReactiver, List<Beneficiaire> beneficiaires) {
        Demande demande = getDemande(demandeId);

        if (!demande.getAgent().getId().equals(agentId)) {
            throw new RuntimeException("Cette demande ne vous appartient pas");
        }

        StatutDemande ancien = demande.getStatut();

        if (ancien != StatutDemande.EN_ATTENTE && ancien != StatutDemande.A_CORRIGER) {
            throw new RuntimeException("Cette demande ne peut plus être modifiée");
        }

        validerReferentiels(typeDemande, categorieDemande, typeCode);

        if (objetDemande != null && !objetDemande.isBlank()) demande.setObjetDemande(objetDemande);
        if (typeDemande != null && !typeDemande.isBlank()) demande.setTypeDemande(typeDemande);
        if (typeCode != null && !typeCode.isBlank()) demande.setTypeCode(typeCode);
        if (motifDemande != null) demande.setMotifDemande(motifDemande);
        if (categorieDemande != null && !categorieDemande.isBlank()) demande.setCategorieDemande(categorieDemande);
        if (echeanceDemande != null) demande.setEcheanceDemande(echeanceDemande);
        if (instructionDemande != null) demande.setInstructionDemande(instructionDemande);
        demande.setCodeADesactiver(codeADesactiver);
        demande.setCodeAReactiver(codeAReactiver);

        if (beneficiaires != null) {
            List<Beneficiaire> beneficiairesActuels = demande.getBeneficiaires();
            if (beneficiairesActuels == null) {
                beneficiairesActuels = new ArrayList<>();
                demande.setBeneficiaires(beneficiairesActuels);
            } else {
                beneficiairesActuels.clear();
            }
            for (Beneficiaire beneficiaire : beneficiaires) {
                beneficiaire.setDemande(demande);
                beneficiairesActuels.add(beneficiaire);
            }
        }

        if (ancien == StatutDemande.A_CORRIGER) {
            demande.setStatut(StatutDemande.CORRIGEE);
        }

        Demande saved = demandeRepository.save(demande);

        enregistrerHistorique(saved, ancien, saved.getStatut(),
                "Modification de la demande", null, demande.getAgent());

        if (ancien == StatutDemande.A_CORRIGER) {
            notifierValidateurDirectionCorrection(saved, demande.getAgent().getDirection().getStructure());
        }

        return saved;
    }

    public List<Demande> getDemandesAValider(Long validateurId) {
        Agent validateur = agentRepository.findById(validateurId)
                .orElseThrow(() -> new RuntimeException("Agent introuvable"));

        return demandeRepository.findByStatutAndAgentDirectionStructureId(
                StatutDemande.EN_ATTENTE,
                validateur.getDirection().getStructure().getId()
        );
    }

    public List<Demande> getDemandesStructure(Long validateurId) {
        Agent validateur = agentRepository.findById(validateurId)
                .orElseThrow(() -> new RuntimeException("Agent introuvable"));

        return demandeRepository.findByAgentDirectionStructureId(
                validateur.getDirection().getStructure().getId()
        );
    }

    public Demande validerDemande(Long demandeId, Long validateurId, String commentaire) {
        Demande demande = getDemande(demandeId);
        Agent validateur = getAgent(validateurId);

        verifierRole(validateur, Role.AGENT_VALIDATEUR);
        verifierDirectionValidateur(demande, validateur);

        StatutDemande ancien = demande.getStatut();
        demande.setStatut(StatutDemande.VALIDEE);
        demandeRepository.save(demande);

        enregistrerHistorique(demande, ancien, StatutDemande.VALIDEE,
                "Validation de la demande", commentaire, validateur);

        notifierAgent(demande, demande.getAgent(),
                "Votre demande a été validée",
                commentaire,
                StatutDemande.VALIDEE);

        notifierChefDeService(demande);

        return demande;
    }

    public Demande rejeterPourCorrection(Long demandeId, Long validateurId, String motif) {
        Demande demande = getDemande(demandeId);
        Agent validateur = getAgent(validateurId);

        verifierRole(validateur, Role.AGENT_VALIDATEUR);
        verifierDirectionValidateur(demande, validateur);

        StatutDemande ancien = demande.getStatut();
        demande.setStatut(StatutDemande.A_CORRIGER);
        demandeRepository.save(demande);

        enregistrerHistorique(demande, ancien, StatutDemande.A_CORRIGER,
                "Rejet pour correction", motif, validateur);

        notifierAgent(demande, demande.getAgent(),
                "Votre demande nécessite une correction.",
                motif,
                StatutDemande.A_CORRIGER);

        return demande;
    }

    public Demande rejeterDefinitivement(Long demandeId, Long validateurId, String motif) {
        Demande demande = getDemande(demandeId);
        Agent validateur = getAgent(validateurId);

        verifierRole(validateur, Role.AGENT_VALIDATEUR);
        verifierDirectionValidateur(demande, validateur);

        StatutDemande ancien = demande.getStatut();
        demande.setStatut(StatutDemande.REJETEE);
        demandeRepository.save(demande);

        enregistrerHistorique(demande, ancien, StatutDemande.REJETEE,
                "Rejet définitif", motif, validateur);

        notifierAgent(demande, demande.getAgent(),
                "Votre demande a été rejetée définitivement.",
                motif,
                StatutDemande.REJETEE);

        return demande;
    }

    public List<Demande> getDemandesATraiter() {
        return demandeRepository.findByStatut(StatutDemande.VALIDEE);
    }

    public Demande prendreEnCharge(Long demandeId, Long chefId) {
        Demande demande = getDemande(demandeId);
        Agent chef = getAgent(chefId);

        verifierRole(chef, Role.CHEF_DE_SERVICE);

        StatutDemande ancien = demande.getStatut();
        demande.setStatut(StatutDemande.EN_COURS);
        demandeRepository.save(demande);

        enregistrerHistorique(demande, ancien, StatutDemande.EN_COURS,
                "Prise en charge", null, chef);

        return demande;
    }

    public List<Demande> getToutesLesDemandes() {
        return demandeRepository.findAll();
    }

    public List<Historique> getHistoriqueDemande(Long demandeId) {
        return historiqueRepository.findByDemandeIdOrderByDateActionAsc(demandeId);
    }

    private Demande getDemande(Long id) {
        return demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));
    }

    private Agent getAgent(Long id) {
        return agentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent introuvable"));
    }

    private void validerReferentiels(String typeDemande, String categorieDemande, String typeCode) {
        boolean typesInvalides = typeDemande == null || typeDemande.isBlank();
        if (!typesInvalides) {
            String[] typesSelectionnes = typeDemande.split("\\s*\\+\\s*");
            typesInvalides = typesSelectionnes.length == 0;
            for (String typeSelectionne : typesSelectionnes) {
                if (typeSelectionne.isBlank()
                        || typeDemandeRepository.findByLibelleIgnoreCase(typeSelectionne).isEmpty()) {
                    typesInvalides = true;
                    break;
                }
            }
        }
        if (typesInvalides) {
            throw new RuntimeException("Le type de demande sélectionné est invalide");
        }
        if (categorieDemande == null || categorieDemande.isBlank()) {
            throw new RuntimeException("L'application sélectionnée est invalide");
        }
        List<CategorieCode> categories = new ArrayList<>();
        for (String categorieSelectionnee : categorieDemande.split("\\s*\\+\\s*")) {
            if (categorieSelectionnee.isBlank()) {
                throw new RuntimeException("L'application sélectionnée est invalide");
            }
            categories.add(categorieCodeRepository.findByLibelleIgnoreCase(categorieSelectionnee)
                    .orElseThrow(() -> new RuntimeException("L'application sélectionnée est invalide")));
        }
        boolean typesCodeInvalides = typeCode == null || typeCode.isBlank();
        if (!typesCodeInvalides) {
            String[] typesCodeSelectionnes = typeCode.split("\\s*\\+\\s*");
            for (String typeCodeSelectionne : typesCodeSelectionnes) {
                boolean profilTrouve = !typeCodeSelectionne.isBlank() && categories.stream().anyMatch(categorie ->
                        typeCodeRepository.findByLibelleIgnoreCaseAndCategorie_Id(typeCodeSelectionne, categorie.getId()).isPresent());
                if (!profilTrouve) {
                    typesCodeInvalides = true;
                    break;
                }
            }
        }
        if (typesCodeInvalides) {
            throw new RuntimeException("Le profil ne correspond à aucune application sélectionnée");
        }
    }

    private void verifierRole(Agent agent, Role roleAttendu) {
        if (agent.getRole() != roleAttendu) {
            throw new RuntimeException("Action non autorisée");
        }
    }

    private void verifierDirectionValidateur(Demande demande, Agent validateur) {
        if (!demande.getAgent().getDirection().getStructure().getId()
                .equals(validateur.getDirection().getStructure().getId())) {
            throw new RuntimeException("Direction non autorisée");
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

    private void notifierAgent(Demande demande, Agent destinataire,
                               String message, String motif,
                               StatutDemande statut) {
        Notification n = new Notification();
        n.setDemande(demande);
        n.setDestinataire(destinataire);
        n.setMessage(message);
        n.setMotifRejet(motif);
        n.setStatutConcerne(statut);
        n.setDateEnvoi(LocalDateTime.now());
        n.setLue(false);
        notificationRepository.save(n);
    }

    private void notifierValidateurDirection(Demande demande, Structure structure) {
        List<Agent> validateurs = agentRepository
                .findByRoleAndDirectionStructureId(Role.AGENT_VALIDATEUR, structure.getId());

        for (Agent v : validateurs) {
            notifierAgent(demande, v,
                    "Nouvelle demande à valider",
                    null,
                    StatutDemande.EN_ATTENTE);
        }
    }

    private void notifierValidateurDirectionCorrection(Demande demande, Structure structure) {
        List<Agent> validateurs = agentRepository
                .findByRoleAndDirectionStructureId(Role.AGENT_VALIDATEUR, structure.getId());

        for (Agent v : validateurs) {
            notifierAgent(demande, v,
                    "Demande corrigée à revalider",
                    null,
                    StatutDemande.CORRIGEE);
        }
    }

    private void notifierChefDeService(Demande demande) {
        List<Agent> chefs = agentRepository.findByRole(Role.CHEF_DE_SERVICE);

        for (Agent c : chefs) {
            notifierAgent(demande, c,
                    "Demande validée à traiter",
                    null,
                    StatutDemande.VALIDEE);
        }
    }
}
