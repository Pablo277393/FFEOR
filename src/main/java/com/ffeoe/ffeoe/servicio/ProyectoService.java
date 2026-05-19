package com.ffeoe.ffeoe.servicio;

import com.ffeoe.ffeoe.dominio.Proyecto;
import java.util.List;
import java.util.Optional;

public interface ProyectoService {
    List<Proyecto> findAll();

    Optional<Proyecto> findById(Long id);

    Proyecto save(Proyecto proyecto);

    void deleteById(Long id);
}
