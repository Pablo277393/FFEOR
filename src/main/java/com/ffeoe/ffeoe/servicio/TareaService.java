package com.ffeoe.ffeoe.servicio;

import com.ffeoe.ffeoe.dominio.Tarea;
import java.util.List;
import java.util.Optional;

public interface TareaService {
    List<Tarea> findAll();

    Optional<Tarea> findById(Long id);

    Tarea save(Tarea tarea);

    void deleteById(Long id);
}
