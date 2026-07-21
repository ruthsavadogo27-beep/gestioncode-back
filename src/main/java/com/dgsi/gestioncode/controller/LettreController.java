package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.AgentIdDTO;
import com.dgsi.gestioncode.dto.LettreDTO;
import com.dgsi.gestioncode.dto.LettreResponse;
import com.dgsi.gestioncode.dto.DemandeResponse;
import com.dgsi.gestioncode.dto.VerificationLettreResponse;
import com.dgsi.gestioncode.service.LettreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lettre")
public class LettreController {

    private final LettreService lettreService;

    public LettreController(LettreService lettreService) {
        this.lettreService = lettreService;
    }

    @PostMapping("/inserer-code")
    public ResponseEntity<LettreResponse> insererCode(@RequestBody LettreDTO dto) {
        return ResponseEntity.ok(
                new LettreResponse(lettreService.insererCodeDansLettre(
                        dto.getDemandeId(), dto.getChefId(), dto.getCodeIds(),
                        dto.getReference(), dto.getObjet(), dto.getContenu())));
    }

    @GetMapping("/en-cours")
    public ResponseEntity<List<DemandeResponse>> getDemandesEnCours() {
        return ResponseEntity.ok(
                lettreService.getDemandesEnCours()
                        .stream()
                        .map(DemandeResponse::new)
                        .toList());
    }

    @GetMapping("/demande/{demandeId}")
    public ResponseEntity<LettreResponse> getLettreParDemande(@PathVariable Long demandeId) {
        return lettreService.getLettreParDemande(demandeId)
                .map(lettre -> ResponseEntity.ok(new LettreResponse(lettre)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/verifier/{codeVerification}")
    public ResponseEntity<VerificationLettreResponse> verifierLettre(@PathVariable String codeVerification) {
        return lettreService.verifierLettre(codeVerification)
                .map(lettre -> ResponseEntity.ok(new VerificationLettreResponse(lettre)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/notifier-validateur/{demandeId}")
    public ResponseEntity<DemandeResponse> notifierValidateur(
            @PathVariable Long demandeId,
            @RequestBody AgentIdDTO dto) {
        return ResponseEntity.ok(
                new DemandeResponse(lettreService.notifierValidateur(
                        demandeId, dto.getAgentId())));
    }

    @PutMapping("/transferer/{demandeId}")
    public ResponseEntity<LettreResponse> transfererLettre(
            @PathVariable Long demandeId,
            @RequestBody AgentIdDTO dto) {
        return ResponseEntity.ok(
                new LettreResponse(lettreService.transfererLettreAgentDemandeur(
                        demandeId, dto.getAgentId())));
    }

    @PutMapping("/telecharger/{demandeId}")
    public ResponseEntity<LettreResponse> telechargerLettre(
            @PathVariable Long demandeId,
            @RequestBody AgentIdDTO dto) {
        return ResponseEntity.ok(
                new LettreResponse(lettreService.telechargerLettre(
                        demandeId, dto.getAgentId())));
    }
}
