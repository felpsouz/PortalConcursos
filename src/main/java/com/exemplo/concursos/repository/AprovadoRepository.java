package com.exemplo.concursos.repository;

import com.exemplo.concursos.model.Aprovado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AprovadoRepository extends JpaRepository<Aprovado, Long> {
}