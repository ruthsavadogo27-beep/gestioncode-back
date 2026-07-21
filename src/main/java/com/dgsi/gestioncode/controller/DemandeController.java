package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.*;
import com.dgsi.gestioncode.model.Beneficiaire;
import com.dgsi.gestioncode.model.Demande;
import com.dgsi.gestioncode.model.Historique;
import com.dgsi.gestioncode.repository.LettreRepository;
import com.dgsi.gestioncode.service.DemandeService;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/demandes")
public class DemandeController {

    private final DemandeService demandeService;
    private final LettreRepository lettreRepository;

    public DemandeController(DemandeService demandeService, LettreRepository lettreRepository) {
        this.demandeService = demandeService;
        this.lettreRepository = lettreRepository;
    }

    private DemandeResponse toResponse(Demande demande) {
        DemandeResponse response = new DemandeResponse(demande);
        response.setLettreGeneree(lettreRepository.existsByDemandeId(demande.getId()));
        return response;
    }

    @PostMapping("/soumettre")
    public ResponseEntity<DemandeResponse> soumettreDemande(@RequestBody SoumettreDemandeDTO dto) {
        List<Beneficiaire> beneficiaires = dto.getBeneficiaires() == null ? List.of() :
                dto.getBeneficiaires().stream().map(b -> {
                    Beneficiaire beneficiaire = new Beneficiaire();
                    beneficiaire.setNom(b.getNom());
                    beneficiaire.setPrenom(b.getPrenom());
                    beneficiaire.setMatricule(b.getMatricule());
                    beneficiaire.setEmail(b.getEmail());
                    beneficiaire.setCategorieDemande(b.getCategorieDemande());
                    beneficiaire.setTypeCode(b.getTypeCode());
                    beneficiaire.setTypeDemande(b.getTypeDemande());
                    beneficiaire.setCodeADesactiver(b.getCodeADesactiver());
                    beneficiaire.setCodeAReactiver(b.getCodeAReactiver());
                    return beneficiaire;
                }).toList();

        return ResponseEntity.ok(
                toResponse(
                        demandeService.soumettreDemande(
                                dto.getAgentId(),
                                dto.getDateSoumission(),
                                dto.getObjetDemande(),
                                dto.getTypeDemande(),
                                dto.getTypeCode(),
                                dto.getMotifDemande(),
                                dto.getCategorieDemande(),
                                dto.getEcheanceDemande(),
                                dto.getInstructionDemande(),
                                dto.getCodeADesactiver(),
                                dto.getCodeAReactiver(),
                                beneficiaires
                        )
                )
        );
    }

    @PutMapping("/{demandeId}/modifier")
    public ResponseEntity<DemandeResponse> modifierDemande(
            @PathVariable Long demandeId,
            @RequestBody ModifierDemandeDTO dto) {
        List<Beneficiaire> beneficiaires = dto.getBeneficiaires() == null ? null :
                dto.getBeneficiaires().stream().map(b -> {
                    Beneficiaire beneficiaire = new Beneficiaire();
                    beneficiaire.setNom(b.getNom());
                    beneficiaire.setPrenom(b.getPrenom());
                    beneficiaire.setMatricule(b.getMatricule());
                    beneficiaire.setEmail(b.getEmail());
                    beneficiaire.setCategorieDemande(b.getCategorieDemande());
                    beneficiaire.setTypeCode(b.getTypeCode());
                    beneficiaire.setTypeDemande(b.getTypeDemande());
                    beneficiaire.setCodeADesactiver(b.getCodeADesactiver());
                    beneficiaire.setCodeAReactiver(b.getCodeAReactiver());
                    return beneficiaire;
                }).toList();
        return ResponseEntity.ok(
                toResponse(
                        demandeService.modifierDemande(
                                demandeId, dto.getAgentId(), dto.getObjetDemande(),
                                dto.getTypeDemande(), dto.getTypeCode(), dto.getMotifDemande(),
                                dto.getCategorieDemande(), dto.getEcheanceDemande(),
                                dto.getInstructionDemande(), dto.getCodeADesactiver(),
                                dto.getCodeAReactiver(), beneficiaires
                        )
                )
        );
    }

    @GetMapping("/mes-demandes/{agentId}")
    public ResponseEntity<List<DemandeResponse>> getMesDemandes(@PathVariable Long agentId) {
        return ResponseEntity.ok(
                demandeService.getMesDemandes(agentId)
                        .stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    @GetMapping("/recherche")
    public ResponseEntity<Page<DemandeResponse>> rechercherDemandes(
            @RequestParam Long agentId,
            @RequestParam(required = false) String recherche,
            @RequestParam(required = false) com.dgsi.gestioncode.model.StatutDemande statut,
            @RequestParam(required = false) String direction,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int taille,
            @RequestParam(defaultValue = "date") String tri,
            @RequestParam(defaultValue = "desc") String ordre) {
        return ResponseEntity.ok(demandeService.rechercherDemandes(
                agentId, recherche, statut, direction, page, taille, tri, ordre
        ).map(this::toResponse));
    }

    @GetMapping("/{demandeId}")
    public ResponseEntity<DemandeResponse> getDemandeParId(@PathVariable Long demandeId) {
        return ResponseEntity.ok(toResponse(demandeService.getDemandeParId(demandeId)));
    }

    @GetMapping("/a-valider/{validateurId}")
    public ResponseEntity<List<DemandeResponse>> getDemandesAValider(@PathVariable Long validateurId) {
        return ResponseEntity.ok(
                demandeService.getDemandesAValider(validateurId)
                        .stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    @GetMapping("/structure/{validateurId}")
    public ResponseEntity<List<DemandeResponse>> getDemandesStructure(@PathVariable Long validateurId) {
        return ResponseEntity.ok(
                demandeService.getDemandesStructure(validateurId)
                        .stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    @PutMapping("/{demandeId}/valider")
    public ResponseEntity<DemandeResponse> validerDemande(
            @PathVariable Long demandeId,
            @RequestBody ValiderDemandeDTO dto
    ) {
        return ResponseEntity.ok(
                toResponse(
                        demandeService.validerDemande(
                                demandeId,
                                dto.getValidateurId(),
                                dto.getCommentaire()
                        )
                )
        );
    }

    @PutMapping("/{demandeId}/rejeter-correction")
    public ResponseEntity<DemandeResponse> rejeterPourCorrection(
            @PathVariable Long demandeId,
            @RequestBody RejeterDemandeDTO dto
    ) {
        return ResponseEntity.ok(
                toResponse(
                        demandeService.rejeterPourCorrection(
                                demandeId,
                                dto.getValidateurId(),
                                dto.getMotif()
                        )
                )
        );
    }

    @PutMapping("/{demandeId}/rejeter-definitif")
    public ResponseEntity<DemandeResponse> rejeterDefinitivement(
            @PathVariable Long demandeId,
            @RequestBody RejeterDemandeDTO dto
    ) {
        return ResponseEntity.ok(
                toResponse(
                        demandeService.rejeterDefinitivement(
                                demandeId,
                                dto.getValidateurId(),
                                dto.getMotif()
                        )
                )
        );
    }

    @GetMapping("/a-traiter")
    public ResponseEntity<List<DemandeResponse>> getDemandesATraiter() {
        return ResponseEntity.ok(
                demandeService.getDemandesATraiter()
                        .stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    @PutMapping("/{demandeId}/prendre-en-charge")
    public ResponseEntity<DemandeResponse> prendreEnCharge(
            @PathVariable Long demandeId,
            @RequestBody AgentIdDTO dto
    ) {
        return ResponseEntity.ok(
                toResponse(
                        demandeService.prendreEnCharge(demandeId, dto.getAgentId())
                )
        );
    }

    @GetMapping("/toutes")
    public ResponseEntity<List<DemandeResponse>> getToutesLesDemandes() {
        return ResponseEntity.ok(
                demandeService.getToutesLesDemandes()
                        .stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    @GetMapping("/{demandeId}/historique")
    public ResponseEntity<List<Historique>> getHistoriqueDemande(@PathVariable Long demandeId) {
        return ResponseEntity.ok(
                demandeService.getHistoriqueDemande(demandeId)
        );
    }
}
