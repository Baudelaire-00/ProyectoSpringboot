package com.proyecto.proyectospringboot.service;

import com.proyecto.proyectospringboot.model.Alumno;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface AlumnoService {

    Page<Alumno> findAll(Pageable pageable);
    Optional<Alumno> findById(Integer id);
    Alumno create(Alumno profesor);
    Alumno update(Integer id, Alumno profesor);
    void deleteById(Integer id);
}
