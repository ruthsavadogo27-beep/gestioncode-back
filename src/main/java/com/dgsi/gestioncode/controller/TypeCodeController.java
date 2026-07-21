package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.TypeCodeDTO;
import com.dgsi.gestioncode.model.TypeCode;
import com.dgsi.gestioncode.service.TypeCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/types-code")
public class TypeCodeController {
    private final TypeCodeService service;
    public TypeCodeController(TypeCodeService service) { this.service = service; }

    @GetMapping public List<TypeCode> lister(@RequestParam(required = false) Long categorieId) { return service.lister(categorieId); }
    @GetMapping("/{id}") public TypeCode trouver(@PathVariable Long id) { return service.trouver(id); }
    @PostMapping public TypeCode creer(@RequestBody TypeCodeDTO dto) { return service.creer(dto.getLibelle(), dto.getCategorieId()); }
    @PutMapping("/{id}") public TypeCode modifier(@PathVariable Long id, @RequestBody TypeCodeDTO dto) { return service.modifier(id, dto.getLibelle(), dto.getCategorieId()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> supprimer(@PathVariable Long id) { service.supprimer(id); return ResponseEntity.noContent().build(); }
}
