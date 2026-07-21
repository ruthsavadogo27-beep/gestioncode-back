package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Lettre;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LettreRepository extends JpaRepository<Lettre, Long> {
    Optional<Lettre> findByReference(String reference);
    Optional<Lettre> findByDemandeId(Long demandeId);
    Optional<Lettre> findByCodeVerification(String codeVerification);
    List<Lettre> findByAgentId(Long agentId);
    boolean existsByDemandeId(Long demandeId);
}
