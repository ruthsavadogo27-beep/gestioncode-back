package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.TypeCode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TypeCodeRepository extends JpaRepository<TypeCode, Long> {
    List<TypeCode> findByCategorie_IdOrderById(Long categorieId);
    Optional<TypeCode> findByLibelleIgnoreCaseAndCategorie_Id(String libelle, Long categorieId);
    boolean existsByCategorie_Id(Long categorieId);
}
