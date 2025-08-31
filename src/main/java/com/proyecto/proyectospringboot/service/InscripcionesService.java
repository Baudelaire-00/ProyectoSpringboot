package com.proyecto.proyectospringboot.service;

import com.proyecto.proyectospringboot.model.Inscripciones;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface InscripcionesService {
    Page<Inscripciones> findAll(Pageable pageable);
    Optional<Inscripciones> findById(Long id);
    Inscripciones create(Inscripciones inscripciones);
    Inscripciones update(Long id, Inscripciones inscripciones);
    void deleteById(Long id);
}
