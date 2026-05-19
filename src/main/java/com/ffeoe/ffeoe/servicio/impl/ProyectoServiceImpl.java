package com.ffeoe.ffeoe.servicio.impl;

import com.ffeoe.ffeoe.dominio.Proyecto;
import com.ffeoe.ffeoe.repositorio.ProyectoRepository;
import com.ffeoe.ffeoe.servicio.ProyectoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProyectoServiceImpl implements ProyectoService {

    private final ProyectoRepository proyectoRepository;

    @Override
    public List<Proyecto> findAll() {
        return proyectoRepository.findAll();
    }

    @Override
    public Optional<Proyecto> findById(Long id) {
        return proyectoRepository.findById(id);
    }

    @Override
    public Proyecto save(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    @Override
    public void deleteById(Long id) {
        proyectoRepository.deleteById(id);
    }
}
