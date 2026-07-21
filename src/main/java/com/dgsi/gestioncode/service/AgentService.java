package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.Agent;
import com.dgsi.gestioncode.model.Direction;
import com.dgsi.gestioncode.model.Role;
import com.dgsi.gestioncode.repository.AgentRepository;
import com.dgsi.gestioncode.repository.DirectionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class AgentService {
    private final AgentRepository agentRepository;
    private final DirectionRepository directionRepository;

    public AgentService(AgentRepository agentRepository,
                        DirectionRepository directionRepository) {
        this.agentRepository = agentRepository;
        this.directionRepository = directionRepository;
    }

    public Agent creerAgent(String nom, String prenom, String matricule,
                            String fonction, String email,
                            String motDePasse, Role role, Long directionId) {

        if (agentRepository.findByMatricule(matricule).isPresent()) {
            throw new RuntimeException("Ce matricule existe déjà");
        }

        if (agentRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Cet email existe déjà");
        }

        Direction direction = directionRepository.findById(directionId)
                .orElseThrow(() -> new RuntimeException("Direction introuvable"));

        Agent agent = new Agent();
        agent.setNom(nom);
        agent.setPrenom(prenom);
        agent.setMatricule(matricule);
        agent.setFonction(fonction);
        agent.setEmail(email);
        agent.setMotDePasse(motDePasse);
        agent.setRole(role);
        agent.setDirection(direction);

        return agentRepository.save(agent);
    }

    public Agent modifierAgent(Long agentId, String nom, String prenom,
                               String fonction, String email, Role role,
                               Long directionId, String motDePasse) {
        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent introuvable"));

        if (nom != null && !nom.isBlank()) agent.setNom(nom);
        if (prenom != null && !prenom.isBlank()) agent.setPrenom(prenom);
        if (fonction != null && !fonction.isBlank()) agent.setFonction(fonction);
        if (email != null && !email.isBlank()) agent.setEmail(email);
        if (motDePasse != null && !motDePasse.isBlank()) agent.setMotDePasse(motDePasse);
        if (role != null) agent.setRole(role);
        if (directionId != null) {
            Direction direction = directionRepository.findById(directionId)
                    .orElseThrow(() -> new RuntimeException("Direction introuvable"));
            agent.setDirection(direction);
        }

        return agentRepository.save(agent);
    }

    public void supprimerAgent(Long agentId) {
        if (!agentRepository.existsById(agentId)) {
            throw new RuntimeException("Agent introuvable");
        }
        agentRepository.deleteById(agentId);
    }

    public List<Agent> getTousLesAgents() {
        return agentRepository.findAll();
    }

    public Agent getAgent(Long agentId) {
        return agentRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent introuvable"));
    }

    public List<Agent> getAgentsParDirection(Long directionId) {
        return agentRepository.findByDirectionId(directionId);
    }

    public List<Agent> getAgentsParRole(Role role) {
        return agentRepository.findByRole(role);
    }

    public Agent connecter(String email, String motDePasse) {
        Agent agent = agentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email introuvable"));

        if (!agent.getMotDePasse().equals(motDePasse)) {
            throw new RuntimeException("Mot de passe incorrect");
        }

        return agent;
    }
}