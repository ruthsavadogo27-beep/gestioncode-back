package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Historique;
import com.dgsi.gestioncode.model.StatutDemande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoriqueRepository extends JpaRepository<Historique, Long> {
    List<Historique> findByDemandeId(Long demandeId);
    List<Historique> findByAgentId(Long agentId);
    List<Historique> findByDemandeIdOrderByDateActionAsc(Long demandeId);
    List<Historique> findByNouveauStatut(StatutDemande statut);
}
