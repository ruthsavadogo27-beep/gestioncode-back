package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.Notification;
import com.dgsi.gestioncode.repository.NotificationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class NotificationService {

    private final NotificationRepository notificationRepository;

    // Injection par constructeur
    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // Toutes les notifs d'un agent
    public List<Notification> getMesNotification(Long agentId) {
        // ✅ Remplacement de java.awt.List par java.util.List (via l'import global)
        return notificationRepository.findByDestinataireId(agentId);
    }

    // Notifs non lues uniquement
    public List<Notification> getMesNotificationsNonLues(Long agentId) {
        return notificationRepository.findByDestinataireIdAndLueFalse(agentId);
    }

    // Marquer une notif comme lue
    public Notification marquerCommeLue(Long notificationId) {
        Notification n = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification introuvable"));
        n.setLue(true);
        return notificationRepository.save(n);
    }

    // Marquer toutes les notifs d'un agent comme lues
    public void marquerToutesCommeLues(Long agentId) {
        List<Notification> nonLues = notificationRepository
                .findByDestinataireIdAndLueFalse(agentId);
        for (Notification n : nonLues) {
            n.setLue(true);
            notificationRepository.save(n);
        }
    }

    // Compter les non lues — pour le badge dans le tableau de bord
    public int compterNonLues(Long agentId) {
        return notificationRepository.findByDestinataireIdAndLueFalse(agentId).size();
    }
}