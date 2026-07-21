package com.dgsi.gestioncode.service;


import com.dgsi.gestioncode.model.Ministere;
import com.dgsi.gestioncode.model.Structure;
import com.dgsi.gestioncode.repository.MinistereRepository;
import com.dgsi.gestioncode.repository.StructureRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional

public class StructureService {
        private final StructureRepository structureRepository;
        private final MinistereRepository ministereRepository;

        public StructureService(StructureRepository structureRepository,
                                MinistereRepository ministereRepository) {
            this.structureRepository = structureRepository;
            this.ministereRepository = ministereRepository;
        }

        public List<Structure> getToutesLesStructures() {
            return structureRepository.findAll();
        }

        public Structure getStructure(Long id) {
            return structureRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Structure introuvable"));
        }

        public List<Structure> getStructuresParMinistere(Long ministereId) {
            return structureRepository.findByMinistereId(ministereId);
        }

        public Structure creerStructure(String denomination, String sigle,
                                        String region, Long ministereId) {
            if (sigle != null && !sigle.isBlank() && structureRepository.existsBySigle(sigle)) {
                throw new RuntimeException("Ce sigle existe déjà");
            }

            Ministere ministere = ministereRepository.findById(ministereId)
                    .orElseThrow(() -> new RuntimeException("Ministère introuvable"));

            Structure structure = new Structure();
            structure.setDenomination(denomination);
            structure.setSigle(sigle);
            structure.setRegion(region);
            structure.setMinistere(ministere);

            return structureRepository.save(structure);
        }

        public Structure modifierStructure(Long id, String denomination, String sigle,
                                           String region, Long ministereId) {
            Structure structure = getStructure(id);

            Ministere ministere = ministereRepository.findById(ministereId)
                    .orElseThrow(() -> new RuntimeException("Ministère introuvable"));

            structure.setDenomination(denomination);
            structure.setSigle(sigle);
            structure.setRegion(region);
            structure.setMinistere(ministere);

            return structureRepository.save(structure);
        }

        public void supprimerStructure(Long id) {
            if (!structureRepository.existsById(id)) {
                throw new RuntimeException("Structure introuvable");
            }
            try {
                structureRepository.deleteById(id);
                structureRepository.flush();
            } catch (DataAccessException e) {
                throw new RuntimeException("Impossible de supprimer cette structure : des agents rattachés ont encore des demandes ou des données liées. Traitez-les d'abord.");
            }
        }
}
