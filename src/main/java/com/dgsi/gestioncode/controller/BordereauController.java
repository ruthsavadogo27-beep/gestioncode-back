package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.BordereauResponse;
import com.dgsi.gestioncode.service.BordereauService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bordereaux")
public class BordereauController {

    private final BordereauService bordereauService;

    public BordereauController(BordereauService bordereauService) {
        this.bordereauService = bordereauService;
    }

    @GetMapping("/demande/{demandeId}")
    public ResponseEntity<BordereauResponse> getBordereauParDemande(@PathVariable Long demandeId) {
        return ResponseEntity.ok(
                new BordereauResponse(bordereauService.getBordereauParDemandeEtType(demandeId, "SOUMISSION")));
    }

    @GetMapping("/demande/{demandeId}/reception")
    public ResponseEntity<BordereauResponse> getBordereauReceptionParDemande(@PathVariable Long demandeId) {
        return ResponseEntity.ok(
                new BordereauResponse(bordereauService.getBordereauParDemandeEtType(demandeId, "RECEPTION")));
    }
}
