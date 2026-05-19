package com.ffeoe.ffeoe.repositorio;

import com.ffeoe.ffeoe.dominio.Tecnologia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TecnologiaRepository extends JpaRepository<Tecnologia, Long> {
}
