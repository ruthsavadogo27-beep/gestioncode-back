package com.dgsi.gestioncode.service;


import com.dgsi.gestioncode.model.Ministere;
import com.dgsi.gestioncode.repository.MinistereRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional

public class MinistereService {

        private final MinistereRepository ministereRepository;

        public MinistereService(MinistereRepository ministereRepository) {
            this.ministereRepository = ministereRepository;
        }

        public List<Ministere> getTousLesMinisteres() {
            return ministereRepository.findAll();
        }

        public Ministere getMinistere(Long id) {
            return ministereRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Ministère introuvable"));
        }

        public Ministere creerMinistere(String denomination, String sigle) {
            if (sigle != null && !sigle.isBlank() && ministereRepository.findBySigle(sigle).isPresent()) {
                throw new RuntimeException("Ce sigle existe déjà");
            }
            Ministere ministere = new Ministere();
            ministere.setNom(denomination);
            ministere.setPrenom(sigle);
            return ministereRepository.save(ministere);
        }

        public Ministere modifierMinistere(Long id, String denomination, String sigle) {
            Ministere ministere = getMinistere(id);
            ministere.setNom(denomination);
            ministere.setPrenom(sigle);
            return ministereRepository.save(ministere);
        }

        public void supprimerMinistere(Long id) {
            if (!ministereRepository.existsById(id)) {
                throw new RuntimeException("Ministère introuvable");
            }
            try {
                ministereRepository.deleteById(id);
                ministereRepository.flush();
            } catch (DataAccessException e) {
                throw new RuntimeException("Impossible de supprimer ce ministère : des agents rattachés ont encore des demandes ou des données liées. Traitez-les d'abord.");
            }
        }
}
