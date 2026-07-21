package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Ministere;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MinistereRepository extends JpaRepository<Ministere, Long> {
    Optional<Ministere> findBySigle(String sigle);
    Optional<Ministere> findByDenomination(String denomination);
}
