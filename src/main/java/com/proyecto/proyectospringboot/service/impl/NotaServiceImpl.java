package com.proyecto.proyectospringboot.service.impl;

import com.proyecto.proyectospringboot.model.Nota;
import com.proyecto.proyectospringboot.repository.NotaRepository;
import com.proyecto.proyectospringboot.service.NotaService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class NotaServiceImpl implements NotaService {

    private final NotaRepository notaRepository;

    public NotaServiceImpl(NotaRepository notaRepository) {
        this.notaRepository = notaRepository;
    }

    @Override
    public Page<Nota> findAll(Pageable pageable) {
        return notaRepository.findAll(pageable);
    }

    @Override
    public Optional<Nota> findById(Long id) {
        return notaRepository.findById(id);
    }

    @Override
    public Nota create(Nota asignatura) {
        return notaRepository.save(asignatura);
    }

    @Override
    public Nota update(Long id, Nota asignatura) {
        asignatura.setId_nota(id);
        return notaRepository.save(asignatura);
    }

    @Override
    public void deleteById(Long id) {
        notaRepository.deleteById(id);
    }
}
