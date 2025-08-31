package com.proyecto.proyectospringboot.controller;


import com.proyecto.proyectospringboot.model.Alumno;
import com.proyecto.proyectospringboot.service.AlumnoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {

    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @GetMapping
    public Page<Alumno> getAll(@RequestParam int page, @RequestParam int size) {
        Pageable pageable = PageRequest.of(page, size);
        return alumnoService.findAll(pageable);
    }
    @GetMapping("/{id}")
    public Alumno getById(@RequestParam Integer id) {
        return alumnoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor not found with id: " + id));
    }

    @PostMapping
    public Alumno create(@RequestBody Alumno profesor) {
        return alumnoService.create(profesor);
    }

    @PutMapping("/{id}")
    public Alumno update(@PathVariable Integer id, @RequestBody Alumno profesor) {
        return alumnoService.update(id, profesor);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        alumnoService.deleteById(id);
    }
}
