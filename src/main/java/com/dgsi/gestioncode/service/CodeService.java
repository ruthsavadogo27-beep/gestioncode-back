package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.Beneficiaire;
import com.dgsi.gestioncode.model.Code;
import com.dgsi.gestioncode.repository.BeneficiaireRepository;
import com.dgsi.gestioncode.repository.CodeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class CodeService {

    private final CodeRepository codeRepository;
    private final BeneficiaireRepository beneficiaireRepository;

    public CodeService(CodeRepository codeRepository, BeneficiaireRepository beneficiaireRepository) {
        this.codeRepository = codeRepository;
        this.beneficiaireRepository = beneficiaireRepository;
    }

    public List<Code> getTousLesCodes() {
        return codeRepository.findAll();
    }

    public Code getCode(Long id) {
        return codeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Code introuvable"));
    }

    // ✅ corrigé (profil au lieu de type)
    public List<Code> getCodesParProfil(String profilCode) {
        return codeRepository.findByProfilCode(profilCode);
    }

    // ✅ création adaptée
    public Code creerCode(String valeurCode, String libelleCode, String profilCode, String etatCode, Long beneficiaireId) {
        String operation = etatCode == null ? "ATTRIBUTION" : etatCode.toUpperCase();
        Code codeExistant = codeRepository.findByValeurCode(valeurCode).orElse(null);
        if (codeExistant != null) {
            if (beneficiaireId != null) {
                Beneficiaire beneficiaire = beneficiaireRepository.findById(beneficiaireId)
                        .orElseThrow(() -> new RuntimeException("Bénéficiaire introuvable"));
                codeExistant.setBeneficiaire(beneficiaire);
            }
            if (operation.contains("DESACTIV")) {
                codeExistant.setEtatCode("DESACTIVATION");
                codeExistant.setDateDesactivation(LocalDateTime.now());
                return codeRepository.save(codeExistant);
            }
            if (operation.contains("REACTIV")) {
                codeExistant.setEtatCode("REACTIVATION");
                codeExistant.setDateDesactivation(null);
                return codeRepository.save(codeExistant);
            }
            throw new RuntimeException("Ce code existe déjà");
        }

        Code code = new Code();
        code.setValeurCode(valeurCode);
        code.setLibelleCode(libelleCode);
        code.setProfilCode(profilCode);
        code.setEtatCode(etatCode);
        code.setDateCreation(LocalDateTime.now());
        if (operation.contains("DESACTIV")) {
            code.setDateDesactivation(LocalDateTime.now());
        }

        if (beneficiaireId != null) {
            Beneficiaire beneficiaire = beneficiaireRepository.findById(beneficiaireId)
                    .orElseThrow(() -> new RuntimeException("Bénéficiaire introuvable"));
            code.setBeneficiaire(beneficiaire);
        }

        return codeRepository.save(code);
    }

    // ✅ modification adaptée
    public Code modifierCode(Long id,
                             String valeurCode,
                             String libelleCode,
                             String profilCode,
                             String etatCode) {

        Code code = getCode(id);

        code.setValeurCode(valeurCode);
        code.setLibelleCode(libelleCode);
        code.setProfilCode(profilCode);
        code.setEtatCode(etatCode);

        return codeRepository.save(code);
    }

    public void supprimerCode(Long id) {
        if (!codeRepository.existsById(id)) {
            throw new RuntimeException("Code introuvable");
        }
        codeRepository.deleteById(id);
    }

    public Code desactiverCode(Long id) {
        Code code = getCode(id);
        code.setDateDesactivation(LocalDateTime.now());
        return codeRepository.save(code);
    }
}
