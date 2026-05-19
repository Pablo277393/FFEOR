package com.ffeoe.ffeoe.servicio;

import com.ffeoe.ffeoe.dominio.Tecnologia;
import java.util.List;
import java.util.Optional;

public interface TecnologiaService {
    List<Tecnologia> findAll();

    Optional<Tecnologia> findById(Long id);

    Tecnologia save(Tecnologia tecnologia);

    void deleteById(Long id);
}
