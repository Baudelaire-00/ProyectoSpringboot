package com.proyecto.proyectospringboot.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "notas")
@Data
public class Nota {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id_nota;

    @ManyToOne
    @JoinColumn(name = "id_inscripcion")
    private Inscripciones inscripciones;

    @Column
    private double nota;

    @Column
    private String tipo_evaluacion;

    @Column
    private LocalDate fecha_evaluacion;


}
