package com.proyecto.proyectospringboot.service.impl;

import com.proyecto.proyectospringboot.model.Alumno;
import com.proyecto.proyectospringboot.repository.AlumnoRepository;
import com.proyecto.proyectospringboot.service.AlumnoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AlumnoServiceimpl implements AlumnoService {
    private final AlumnoRepository alumnoRepository;

    public AlumnoServiceimpl(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    @Override
    public Page<Alumno> findAll(Pageable pageable) {
        return alumnoRepository.findAll(pageable);
    }

    @Override
    public Optional<Alumno> findById(Integer id) {
        return alumnoRepository.findById(id);
    }

    @Override
    public Alumno create(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    @Override
    public Alumno update(Integer id, Alumno alumno) {
        alumno.setId_alumno(id);
        return alumnoRepository.save(alumno);
    }

    @Override
    public void deleteById(Integer id) {
        alumnoRepository.deleteById(id);
    }
}
