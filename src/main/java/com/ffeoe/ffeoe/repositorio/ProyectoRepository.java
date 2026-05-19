package com.ffeoe.ffeoe.repositorio;

import com.ffeoe.ffeoe.dominio.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
}
