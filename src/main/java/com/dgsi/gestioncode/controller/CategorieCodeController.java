package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.ReferentielLibelleDTO;
import com.dgsi.gestioncode.model.CategorieCode;
import com.dgsi.gestioncode.service.CategorieCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories-code")
public class CategorieCodeController {
    private final CategorieCodeService service;
    public CategorieCodeController(CategorieCodeService service) { this.service = service; }

    @GetMapping public List<CategorieCode> lister() { return service.lister(); }
    @GetMapping("/{id}") public CategorieCode trouver(@PathVariable Long id) { return service.trouver(id); }
    @PostMapping public CategorieCode creer(@RequestBody ReferentielLibelleDTO dto) { return service.creer(dto.getLibelle()); }
    @PutMapping("/{id}") public CategorieCode modifier(@PathVariable Long id, @RequestBody ReferentielLibelleDTO dto) { return service.modifier(id, dto.getLibelle()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> supprimer(@PathVariable Long id) { service.supprimer(id); return ResponseEntity.noContent().build(); }
}
