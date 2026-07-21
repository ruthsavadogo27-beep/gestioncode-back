package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Bordereau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BordereauRepository extends JpaRepository<Bordereau, Long> {
    Optional<Bordereau> findByNumero(String numero);
    List<Bordereau> findByDemandeId(Long demandeId);
    List<Bordereau> findByAgentId(Long agentId);
    List<Bordereau> findByType(String type);
}
