package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.Direction;
import com.dgsi.gestioncode.model.Structure;
import com.dgsi.gestioncode.repository.DirectionRepository;
import com.dgsi.gestioncode.repository.StructureRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class DirectionService {

    private final DirectionRepository directionRepository;
    private final StructureRepository structureRepository;

    public DirectionService(DirectionRepository directionRepository,
                            StructureRepository structureRepository) {
        this.directionRepository = directionRepository;
        this.structureRepository = structureRepository;
    }

    public List<Direction> getToutesLesDirections() {
        return directionRepository.findAll();
    }

    public Direction getDirection(Long id) {
        return directionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Direction introuvable"));
    }

    public List<Direction> getDirectionsParStructure(Long structureId) {
        return directionRepository.findByStructureId(structureId);
    }

    public Direction creerDirection(String denomination, String sigle, Long structureId) {
        if (sigle != null && !sigle.isBlank() && directionRepository.existsBySigle(sigle)) {
            throw new RuntimeException("Ce sigle existe déjà");
        }

        Structure structure = structureRepository.findById(structureId)
                .orElseThrow(() -> new RuntimeException("Structure introuvable"));

        Direction direction = new Direction();
        direction.setDenomination(denomination);
        direction.setSigle(sigle);
        direction.setStructure(structure);

        return directionRepository.save(direction);
    }

    public Direction modifierDirection(Long id, String denomination, String sigle, Long structureId) {
        Direction direction = getDirection(id);

        if (denomination != null) direction.setDenomination(denomination);
        if (sigle != null) direction.setSigle(sigle);
        if (structureId != null) {
            Structure structure = structureRepository.findById(structureId)
                    .orElseThrow(() -> new RuntimeException("Structure introuvable"));
            direction.setStructure(structure);
        }

        return directionRepository.save(direction);
    }

    public void supprimerDirection(Long id) {
        if (!directionRepository.existsById(id)) {
            throw new RuntimeException("Direction introuvable");
        }
        try {
            directionRepository.deleteById(id);
            directionRepository.flush();
        } catch (DataAccessException e) {
            throw new RuntimeException("Impossible de supprimer cette direction : des agents rattachés ont encore des demandes ou des données liées. Traitez-les d'abord.");
        }
    }
}
