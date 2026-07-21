package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.HistoriqueResponse;
import com.dgsi.gestioncode.service.HistoriqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/historique")
public class HistoriqueController {

    private final HistoriqueService historiqueService;

    public HistoriqueController(HistoriqueService historiqueService) {
        this.historiqueService = historiqueService;
    }

    @GetMapping
    public ResponseEntity<List<HistoriqueResponse>> getToutHistorique() {
        return ResponseEntity.ok(
                historiqueService.getToutHistorique()
                        .stream()
                        .map(HistoriqueResponse::new)
                        .toList());
    }
}
