package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.NotificationResponse;
import com.dgsi.gestioncode.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notification")
public class NotificationController {
        private final NotificationService notificationService;

        public NotificationController(NotificationService notificationService) {
            this.notificationService = notificationService;
        }

        // Toutes les notifs d'un agent
        @GetMapping("/{agentId}")
        public ResponseEntity<List<NotificationResponse>> getMesNotifications(
                @PathVariable Long agentId) {
            return ResponseEntity.ok(
                    notificationService.getMesNotification(agentId)
                            .stream()
                            .map(NotificationResponse::new)
                            .toList());
        }

        // Notifs non lues
        @GetMapping("/{agentId}/non-lues")
        public ResponseEntity<List<NotificationResponse>> getNonLues(
                @PathVariable Long agentId) {
            return ResponseEntity.ok(
                    notificationService.getMesNotificationsNonLues(agentId)
                            .stream()
                            .map(NotificationResponse::new)
                            .toList());
        }

        // Compter non lues — pour badge tableau de bord
        @GetMapping("/{agentId}/compteur")
        public ResponseEntity<Integer> compterNonLues(@PathVariable Long agentId) {
            return ResponseEntity.ok(notificationService.compterNonLues(agentId));
        }

        // Marquer une notif comme lue
        @PutMapping("/{notificationId}/lue")
        public ResponseEntity<NotificationResponse> marquerCommeLue(
                @PathVariable Long notificationId) {
            return ResponseEntity.ok(new NotificationResponse(notificationService.marquerCommeLue(notificationId)));
        }

        // Marquer toutes comme lues
        @PutMapping("/{agentId}/toutes-lues")
        public ResponseEntity<Void> marquerToutesCommeLues(@PathVariable Long agentId) {
            notificationService.marquerToutesCommeLues(agentId);
            return ResponseEntity.ok().build();
        }


}
