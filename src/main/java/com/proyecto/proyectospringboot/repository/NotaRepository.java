package com.proyecto.proyectospringboot.repository;

import com.proyecto.proyectospringboot.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotaRepository extends JpaRepository<Nota, Long> {
}
