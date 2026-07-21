package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.TypeDemande;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TypeDemandeRepository extends JpaRepository<TypeDemande, Long> {
    Optional<TypeDemande> findByLibelleIgnoreCase(String libelle);
}
