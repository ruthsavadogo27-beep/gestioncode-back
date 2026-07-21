package com.dgsi.gestioncode.config;

import com.dgsi.gestioncode.model.CategorieCode;
import com.dgsi.gestioncode.repository.CategorieCodeRepository;
import com.dgsi.gestioncode.repository.TypeCodeRepository;
import com.dgsi.gestioncode.repository.TypeDemandeRepository;
import com.dgsi.gestioncode.model.TypeCode;
import com.dgsi.gestioncode.model.TypeDemande;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class ReferentielInitializer implements CommandLineRunner {
    private final CategorieCodeRepository categorieRepository;
    private final TypeCodeRepository typeCodeRepository;
    private final TypeDemandeRepository typeDemandeRepository;

    public ReferentielInitializer(CategorieCodeRepository categorieRepository, TypeCodeRepository typeCodeRepository,
                                  TypeDemandeRepository typeDemandeRepository) {
        this.categorieRepository = categorieRepository;
        this.typeCodeRepository = typeCodeRepository;
        this.typeDemandeRepository = typeDemandeRepository;
    }

    @Override
    public void run(String... args) {
        if (categorieRepository.findByLibelleIgnoreCase("SIMP").isEmpty()) {
            categorieRepository.findByLibelleIgnoreCase("CIMP")
                    .or(() -> categorieRepository.findByLibelleIgnoreCase("CIMPE"))
                    .ifPresent(categorie -> {
                        categorie.setLibelle("SIMP");
                        categorieRepository.save(categorie);
                    });
        }

        Map<String, List<String>> valeurs = new LinkedHashMap<>();
        valeurs.put("SI-N@FOLO", List.of("Agent", "Responsable"));
        valeurs.put("SIGASPE", List.of("Agent", "Responsable", "Gestionnaire", "Ordonnateur"));
        valeurs.put("SIMP", List.of("Agent", "Responsable"));
        valeurs.put("SIGCM", List.of("Agent", "Responsable", "Consultation Saisie"));
        valeurs.put("CID", List.of("Agent", "Responsable"));
        valeurs.put("CIR", List.of("Agent", "Responsable"));

        valeurs.forEach((libelleCategorie, types) -> {
            CategorieCode categorie = categorieRepository.findByLibelleIgnoreCase(libelleCategorie).orElseGet(() -> {
                CategorieCode nouvelle = new CategorieCode();
                nouvelle.setLibelle(libelleCategorie);
                return categorieRepository.save(nouvelle);
            });
            if ("SIGCM".equals(libelleCategorie)) {
                var typeFusionne = typeCodeRepository.findByLibelleIgnoreCaseAndCategorie_Id("Consultation Saisie", categorie.getId());
                var consultation = typeCodeRepository.findByLibelleIgnoreCaseAndCategorie_Id("Consultation", categorie.getId());
                if (typeFusionne.isEmpty() && consultation.isPresent()) {
                    TypeCode type = consultation.get();
                    type.setLibelle("Consultation Saisie");
                    typeFusionne = java.util.Optional.of(typeCodeRepository.save(type));
                } else if (typeFusionne.isPresent() && consultation.isPresent()
                        && !typeFusionne.get().getId().equals(consultation.get().getId())) {
                    typeCodeRepository.delete(consultation.get());
                }
                typeCodeRepository.findByLibelleIgnoreCaseAndCategorie_Id("Saisie", categorie.getId())
                        .ifPresent(typeCodeRepository::delete);
            }

            types.forEach(libelleType -> {
                TypeCode type = typeCodeRepository.findByLibelleIgnoreCaseAndCategorie_Id(libelleType, categorie.getId())
                    .orElseGet(() -> {
                        TypeCode nouveau = new TypeCode();
                        nouveau.setLibelle(libelleType);
                        nouveau.setCategorie(categorie);
                        return typeCodeRepository.save(nouveau);
                    });
                if (!libelleType.equals(type.getLibelle())) {
                    type.setLibelle(libelleType);
                    typeCodeRepository.save(type);
                }
            });
        });

        List.of("Attribution de code", "Désactivation de code", "Réactivation de code").forEach(libelle ->
                typeDemandeRepository.findByLibelleIgnoreCase(libelle).orElseGet(() -> {
                    TypeDemande nouveau = new TypeDemande();
                    nouveau.setLibelle(libelle);
                    return typeDemandeRepository.save(nouveau);
                }));
    }
}
