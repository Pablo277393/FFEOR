package com.ffeoe.ffeoe.servicio.impl;

import com.ffeoe.ffeoe.dominio.Tecnologia;
import com.ffeoe.ffeoe.repositorio.TecnologiaRepository;
import com.ffeoe.ffeoe.servicio.TecnologiaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TecnologiaServiceImpl implements TecnologiaService {

    private final TecnologiaRepository tecnologiaRepository;

    @Override
    public List<Tecnologia> findAll() {
        return tecnologiaRepository.findAll();
    }

    @Override
    public Optional<Tecnologia> findById(Long id) {
        return tecnologiaRepository.findById(id);
    }

    @Override
    public Tecnologia save(Tecnologia tecnologia) {
        return tecnologiaRepository.save(tecnologia);
    }

    @Override
    public void deleteById(Long id) {
        tecnologiaRepository.deleteById(id);
    }
}
