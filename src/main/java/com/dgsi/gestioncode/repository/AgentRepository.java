package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Agent;
import com.dgsi.gestioncode.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AgentRepository extends JpaRepository<Agent, Long> {

    Optional<Agent> findByMatricule(String matricule);
    Optional<Agent> findByEmail(String email);
    List<Agent> findByRole(Role role);
    List<Agent> findByDirectionId(Long directionId);
    List<Agent> findByRoleAndDirectionStructureId(Role role, Long structureId);
}