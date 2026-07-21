package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.CategorieCode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategorieCodeRepository extends JpaRepository<CategorieCode, Long> {
    Optional<CategorieCode> findByLibelleIgnoreCase(String libelle);
}
