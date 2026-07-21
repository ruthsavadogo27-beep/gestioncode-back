package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Structure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StructureRepository extends JpaRepository<Structure, Long> {
    List<Structure> findByMinistereId(Long ministereId);
    boolean existsBySigle(String sigle);
}
