package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Demande;
import com.dgsi.gestioncode.model.StatutDemande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemandeRepository extends JpaRepository<Demande, Long>, JpaSpecificationExecutor<Demande> {
    List<Demande> findByAgentIdAndStatutNot(Long agentId, StatutDemande statut);
    List<Demande> findByAgentId(Long agentId);
    List<Demande> findByStatutAndAgentDirectionStructureId(StatutDemande statut, Long structureId);
    List<Demande> findByStatut(StatutDemande statut);
    List<Demande> findByAgentDirectionStructureId(Long structureId);
}
