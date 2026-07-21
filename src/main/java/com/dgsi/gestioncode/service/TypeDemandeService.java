package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.TypeDemande;
import com.dgsi.gestioncode.repository.TypeDemandeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class TypeDemandeService {
    private final TypeDemandeRepository repository;

    public TypeDemandeService(TypeDemandeRepository repository) { this.repository = repository; }
    public List<TypeDemande> lister() { return repository.findAll(); }
    public TypeDemande trouver(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Type de demande introuvable")); }

    public TypeDemande creer(String libelle) {
        String valeur = validerLibelle(libelle);
        if (repository.findByLibelleIgnoreCase(valeur).isPresent()) throw new RuntimeException("Ce type de demande existe déjà");
        TypeDemande type = new TypeDemande();
        type.setLibelle(valeur);
        return repository.save(type);
    }

    public TypeDemande modifier(Long id, String libelle) {
        TypeDemande type = trouver(id);
        String valeur = validerLibelle(libelle);
        repository.findByLibelleIgnoreCase(valeur)
                .filter(item -> !item.getId().equals(id))
                .ifPresent(item -> { throw new RuntimeException("Ce type de demande existe déjà"); });
        type.setLibelle(valeur);
        return repository.save(type);
    }

    public void supprimer(Long id) { trouver(id); repository.deleteById(id); }

    private String validerLibelle(String libelle) {
        if (libelle == null || libelle.isBlank()) throw new RuntimeException("Le libellé est obligatoire");
        return libelle.trim();
    }
}
