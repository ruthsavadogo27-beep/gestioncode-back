package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.CategorieCode;
import com.dgsi.gestioncode.repository.CategorieCodeRepository;
import com.dgsi.gestioncode.repository.TypeCodeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class CategorieCodeService {
    private final CategorieCodeRepository repository;
    private final TypeCodeRepository typeCodeRepository;

    public CategorieCodeService(CategorieCodeRepository repository, TypeCodeRepository typeCodeRepository) {
        this.repository = repository;
        this.typeCodeRepository = typeCodeRepository;
    }

    public List<CategorieCode> lister() { return repository.findAll(); }

    public CategorieCode trouver(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
    }

    public CategorieCode creer(String libelle) {
        String valeur = validerLibelle(libelle);
        if (repository.findByLibelleIgnoreCase(valeur).isPresent()) throw new RuntimeException("Cette catégorie existe déjà");
        CategorieCode categorie = new CategorieCode();
        categorie.setLibelle(valeur);
        return repository.save(categorie);
    }

    public CategorieCode modifier(Long id, String libelle) {
        CategorieCode categorie = trouver(id);
        String valeur = validerLibelle(libelle);
        repository.findByLibelleIgnoreCase(valeur)
                .filter(item -> !item.getId().equals(id))
                .ifPresent(item -> { throw new RuntimeException("Cette catégorie existe déjà"); });
        categorie.setLibelle(valeur);
        return repository.save(categorie);
    }

    public void supprimer(Long id) {
        trouver(id);
        if (typeCodeRepository.existsByCategorie_Id(id)) {
            throw new RuntimeException("Supprimez d’abord les types de code liés à cette catégorie");
        }
        repository.deleteById(id);
    }

    private String validerLibelle(String libelle) {
        if (libelle == null || libelle.isBlank()) throw new RuntimeException("Le libellé est obligatoire");
        return libelle.trim();
    }
}
