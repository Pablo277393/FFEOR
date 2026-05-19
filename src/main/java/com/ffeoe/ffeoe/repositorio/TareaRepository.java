package com.ffeoe.ffeoe.repositorio;

import com.ffeoe.ffeoe.dominio.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {
}
