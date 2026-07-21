package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Direction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DirectionRepository extends JpaRepository<Direction, Long> {
    List<Direction> findByStructureId(Long structureId);
    boolean existsBySigle(String sigle);
}
