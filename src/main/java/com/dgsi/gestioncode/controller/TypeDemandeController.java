package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.ReferentielLibelleDTO;
import com.dgsi.gestioncode.model.TypeDemande;
import com.dgsi.gestioncode.service.TypeDemandeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/types-demande")
public class TypeDemandeController {
    private final TypeDemandeService service;
    public TypeDemandeController(TypeDemandeService service) { this.service = service; }

    @GetMapping public List<TypeDemande> lister() { return service.lister(); }
    @GetMapping("/{id}") public TypeDemande trouver(@PathVariable Long id) { return service.trouver(id); }
    @PostMapping public TypeDemande creer(@RequestBody ReferentielLibelleDTO dto) { return service.creer(dto.getLibelle()); }
    @PutMapping("/{id}") public TypeDemande modifier(@PathVariable Long id, @RequestBody ReferentielLibelleDTO dto) { return service.modifier(id, dto.getLibelle()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> supprimer(@PathVariable Long id) { service.supprimer(id); return ResponseEntity.noContent().build(); }
}
