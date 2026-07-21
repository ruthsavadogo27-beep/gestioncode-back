package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.DirectionDto;
import com.dgsi.gestioncode.dto.DirectionResponse;
import com.dgsi.gestioncode.service.DirectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/direction")
public class DirectionController {

    private final DirectionService directionService;

    public DirectionController(DirectionService directionService) {
        this.directionService = directionService;
    }

    @GetMapping
    public ResponseEntity<List<DirectionResponse>> getToutesLesDirections() {
        return ResponseEntity.ok(
                directionService.getToutesLesDirections().stream().map(DirectionResponse::new).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DirectionResponse> getDirection(@PathVariable Long id) {
        return ResponseEntity.ok(new DirectionResponse(directionService.getDirection(id)));
    }

    @GetMapping("/structure/{structureId}")
    public ResponseEntity<List<DirectionResponse>> getDirectionsParStructure(@PathVariable Long structureId) {
        return ResponseEntity.ok(
                directionService.getDirectionsParStructure(structureId).stream().map(DirectionResponse::new).toList());
    }

    @PostMapping("/creer")
    public ResponseEntity<DirectionResponse> creerDirection(@RequestBody DirectionDto dto) {
        return ResponseEntity.ok(
                new DirectionResponse(directionService.creerDirection(
                        dto.getDenomination(), dto.getSigle(), dto.getStructureId())));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DirectionResponse> modifierDirection(
            @PathVariable Long id,
            @RequestBody DirectionDto dto) {
        return ResponseEntity.ok(
                new DirectionResponse(directionService.modifierDirection(
                        id, dto.getDenomination(), dto.getSigle(), dto.getStructureId())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerDirection(@PathVariable Long id) {
        directionService.supprimerDirection(id);
        return ResponseEntity.noContent().build();
    }
}
