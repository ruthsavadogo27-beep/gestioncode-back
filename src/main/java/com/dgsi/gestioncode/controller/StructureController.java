package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.StructureDTO;
import com.dgsi.gestioncode.dto.StructureResponse;
import com.dgsi.gestioncode.service.StructureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/structure")
public class StructureController {

    private final StructureService structureService;

    public StructureController(StructureService structureService) {
        this.structureService = structureService;
    }

    @GetMapping
    public ResponseEntity<List<StructureResponse>> getToutesLesStructures() {
        return ResponseEntity.ok(
                structureService.getToutesLesStructures()
                        .stream()
                        .map(StructureResponse::new)
                        .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StructureResponse> getStructure(@PathVariable Long id) {
        return ResponseEntity.ok(new StructureResponse(structureService.getStructure(id)));
    }

    @GetMapping("/ministere/{ministereId}")
    public ResponseEntity<List<StructureResponse>> getStructuresParMinistere(
            @PathVariable Long ministereId) {
        return ResponseEntity.ok(
                structureService.getStructuresParMinistere(ministereId)
                        .stream()
                        .map(StructureResponse::new)
                        .toList());
    }

    @PostMapping("/creer")
    public ResponseEntity<StructureResponse> creerStructure(@RequestBody StructureDTO dto) {
        return ResponseEntity.ok(
                new StructureResponse(structureService.creerStructure(
                        dto.getDenomination(), dto.getSigle(),
                        dto.getRegion(), dto.getMinistereId())));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StructureResponse> modifierStructure(
            @PathVariable Long id,
            @RequestBody StructureDTO dto) {
        return ResponseEntity.ok(
                new StructureResponse(structureService.modifierStructure(
                        id, dto.getDenomination(), dto.getSigle(),
                        dto.getRegion(), dto.getMinistereId())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerStructure(@PathVariable Long id) {
        structureService.supprimerStructure(id);
        return ResponseEntity.noContent().build();
    }
}
