package com.proyecto.proyectospringboot.model;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.Year;

@Entity
@Table(name = "inscripciones")
@Data
public class Inscripciones {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id_inscripcion;

    @Column
    private Integer anio_escolar;

    @ManyToOne
    @JoinColumn(name = "id_asignatura")
    private Asignatura asignatura;

    @ManyToOne
    @JoinColumn(name = "id_alumno")
    private Alumno alumno;


}
