package com.dgsi.gestioncode.repository;

import com.dgsi.gestioncode.model.Code;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CodeRepository extends JpaRepository<Code, Long> {

    Optional<Code> findByValeurCode(String valeurCode);

    List<Code> findByProfilCode(String profilCode);

    boolean existsByValeurCode(String valeurCode);

}