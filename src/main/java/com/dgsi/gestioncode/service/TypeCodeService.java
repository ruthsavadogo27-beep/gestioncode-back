package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.CategorieCode;
import com.dgsi.gestioncode.model.TypeCode;
import com.dgsi.gestioncode.repository.CategorieCodeRepository;
import com.dgsi.gestioncode.repository.TypeCodeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class TypeCodeService {
    private final TypeCodeRepository repository;
    private final CategorieCodeRepository categorieRepository;

    public TypeCodeService(TypeCodeRepository repository, CategorieCodeRepository categorieRepository) {
        this.repository = repository;
        this.categorieRepository = categorieRepository;
    }

    public List<TypeCode> lister(Long categorieId) {
        return categorieId == null ? repository.findAll() : repository.findByCategorie_IdOrderById(categorieId);
    }

    public TypeCode trouver(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Type de code introuvable"));
    }

    public TypeCode creer(String libelle, Long categorieId) {
        String valeur = validerLibelle(libelle);
        CategorieCode categorie = trouverCategorie(categorieId);
        if (repository.findByLibelleIgnoreCaseAndCategorie_Id(valeur, categorieId).isPresent()) {
            throw new RuntimeException("Ce type de code existe déjà pour cette catégorie");
        }
        TypeCode type = new TypeCode();
        type.setLibelle(valeur);
        type.setCategorie(categorie);
        return repository.save(type);
    }

    public TypeCode modifier(Long id, String libelle, Long categorieId) {
        TypeCode type = trouver(id);
        String valeur = validerLibelle(libelle);
        CategorieCode categorie = trouverCategorie(categorieId);
        repository.findByLibelleIgnoreCaseAndCategorie_Id(valeur, categorieId)
                .filter(item -> !item.getId().equals(id))
                .ifPresent(item -> { throw new RuntimeException("Ce type de code existe déjà pour cette catégorie"); });
        type.setLibelle(valeur);
        type.setCategorie(categorie);
        return repository.save(type);
    }

    public void supprimer(Long id) {
        trouver(id);
        repository.deleteById(id);
    }

    private CategorieCode trouverCategorie(Long id) {
        if (id == null) throw new RuntimeException("La catégorie est obligatoire");
        return categorieRepository.findById(id).orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
    }

    private String validerLibelle(String libelle) {
        if (libelle == null || libelle.isBlank()) throw new RuntimeException("Le libellé est obligatoire");
        return libelle.trim();
    }
}
