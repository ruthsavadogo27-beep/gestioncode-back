package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.CodeDTO;
import com.dgsi.gestioncode.model.Code;
import com.dgsi.gestioncode.service.CodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/code")
public class CodeController {

    private final CodeService codeService;

    public CodeController(CodeService codeService) {
        this.codeService = codeService;
    }

    @GetMapping
    public ResponseEntity<List<Code>> getTousLesCodes() {
        return ResponseEntity.ok(codeService.getTousLesCodes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Code> getCode(@PathVariable Long id) {
        return ResponseEntity.ok(codeService.getCode(id));
    }

    @GetMapping("/profil/{profilCode}")
    public ResponseEntity<List<Code>> getCodesParProfil(@PathVariable String profilCode) {
        return ResponseEntity.ok(codeService.getCodesParProfil(profilCode));
    }

    @PostMapping("/creer")
    public ResponseEntity<Code> creerCode(@RequestBody CodeDTO dto) {
        return ResponseEntity.ok(
                codeService.creerCode(
                        dto.getValeurCode(),
                        dto.getLibelleCode(),
                        dto.getProfilCode(),
                        dto.getEtatCode(),
                        dto.getBeneficiaireId()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Code> modifierCode(
            @PathVariable Long id,
            @RequestBody CodeDTO dto) {

        return ResponseEntity.ok(
                codeService.modifierCode(
                        id,
                        dto.getValeurCode(),
                        dto.getLibelleCode(),
                        dto.getProfilCode(),
                        dto.getEtatCode()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerCode(@PathVariable Long id) {
        codeService.supprimerCode(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/desactiver")
    public ResponseEntity<Code> desactiverCode(@PathVariable Long id) {
        return ResponseEntity.ok(codeService.desactiverCode(id));
    }

}