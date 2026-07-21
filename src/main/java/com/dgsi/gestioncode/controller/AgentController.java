package com.dgsi.gestioncode.controller;

import com.dgsi.gestioncode.dto.AgentCreer;
import com.dgsi.gestioncode.dto.AgentModifier;
import com.dgsi.gestioncode.dto.AgentResponse;
import com.dgsi.gestioncode.dto.Connexion;
import com.dgsi.gestioncode.model.Role;
import com.dgsi.gestioncode.service.AgentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/creer")
    public ResponseEntity<AgentResponse> creerAgent(@RequestBody AgentCreer dto) {
        return ResponseEntity.ok(
                new AgentResponse(agentService.creerAgent(
                        dto.getNom(), dto.getPrenom(), dto.getMatricule(),
                        dto.getFonction(), dto.getEmail(), dto.getMotDePasse(),
                        dto.getRole(), dto.getDirectionId())));
    }

    @PutMapping("/{agentId:\\d+}")
    public ResponseEntity<AgentResponse> modifierAgent(
            @PathVariable Long agentId,
            @RequestBody AgentModifier dto) {
        return ResponseEntity.ok(
                new AgentResponse(agentService.modifierAgent(
                        agentId, dto.getNom(), dto.getPrenom(),
                        dto.getFonction(), dto.getEmail(),
                        dto.getRole(), dto.getDirectionId(), dto.getMotDePasse())));
    }

    @DeleteMapping("/{agentId:\\d+}")
    public ResponseEntity<Void> supprimerAgent(@PathVariable Long agentId) {
        agentService.supprimerAgent(agentId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AgentResponse>> getTousLesAgents() {
        return ResponseEntity.ok(
                agentService.getTousLesAgents()
                        .stream()
                        .map(AgentResponse::new)
                        .toList());
    }

    @GetMapping("/{agentId:\\d+}")
    public ResponseEntity<AgentResponse> getAgent(@PathVariable Long agentId) {
        return ResponseEntity.ok(new AgentResponse(agentService.getAgent(agentId)));
    }

    @GetMapping("/direction/{directionId}")
    public ResponseEntity<List<AgentResponse>> getAgentsParDirection(
            @PathVariable Long directionId) {
        return ResponseEntity.ok(
                agentService.getAgentsParDirection(directionId)
                        .stream()
                        .map(AgentResponse::new)
                        .toList());
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<List<AgentResponse>> getAgentsParRole(@PathVariable Role role) {
        return ResponseEntity.ok(
                agentService.getAgentsParRole(role)
                        .stream()
                        .map(AgentResponse::new)
                        .toList());
    }

    @PostMapping("/connexion")
    public ResponseEntity<AgentResponse> connecter(@RequestBody Connexion dto) {
        return ResponseEntity.ok(
                new AgentResponse(agentService.connecter(
                        dto.getEmail(), dto.getMotDePasse())));
    }
}