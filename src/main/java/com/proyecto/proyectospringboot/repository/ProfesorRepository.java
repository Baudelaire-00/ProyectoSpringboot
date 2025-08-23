package com.proyecto.proyectospringboot.repository;

import com.proyecto.proyectospringboot.model.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfesorRepository extends JpaRepository<Profesor, Integer> {
}
