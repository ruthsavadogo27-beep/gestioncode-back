package com.dgsi.gestioncode.service;

import com.dgsi.gestioncode.model.Historique;
import com.dgsi.gestioncode.repository.HistoriqueRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class HistoriqueService {

    private final HistoriqueRepository historiqueRepository;

    public HistoriqueService(HistoriqueRepository historiqueRepository) {
        this.historiqueRepository = historiqueRepository;
    }

    public List<Historique> getToutHistorique() {
        return historiqueRepository.findAll(Sort.by(Sort.Direction.DESC, "dateAction"));
    }
}
