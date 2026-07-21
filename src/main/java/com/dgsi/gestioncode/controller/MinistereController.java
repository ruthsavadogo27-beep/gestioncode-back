package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.MinistereDto;
import com.dgsi.gestioncode.model.Ministere;
import com.dgsi.gestioncode.service.MinistereService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ministere")
public class MinistereController {

    private final MinistereService ministereService;

    public MinistereController(MinistereService ministereService) {
        this.ministereService = ministereService;
    }

    @GetMapping
    public ResponseEntity<List<Ministere>> getTousLesMinisteres() {
        return ResponseEntity.ok(ministereService.getTousLesMinisteres());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ministere> getMinistere(@PathVariable Long id) {
        return ResponseEntity.ok(ministereService.getMinistere(id));
    }

    @PostMapping("/creer")
    public ResponseEntity<Ministere> creerMinistere(@RequestBody MinistereDto dto) {
        return ResponseEntity.ok(
                ministereService.creerMinistere(dto.getDenomination(), dto.getSigle()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ministere> modifierMinistere(
            @PathVariable Long id,
            @RequestBody MinistereDto dto) {
        return ResponseEntity.ok(
                ministereService.modifierMinistere(id, dto.getDenomination(), dto.getSigle()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerMinistere(@PathVariable Long id) {
        ministereService.supprimerMinistere(id);
        return ResponseEntity.noContent().build();
    }
}