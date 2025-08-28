package org.example.universomagico.repository;

import org.example.universomagico.model.Historias;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoriasRepository extends JpaRepository<Historias,Long> {
}
