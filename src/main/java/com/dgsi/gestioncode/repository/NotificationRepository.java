package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Notification;
import com.dgsi.gestioncode.model.StatutDemande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByDestinataireId(Long agentId);
    List<Notification> findByDestinataireIdAndLueFalse(Long agentId); // non lues
    List<Notification> findByDemandeId(Long demandeId);
    List<Notification> findByStatutConcerne(StatutDemande statut);
}
