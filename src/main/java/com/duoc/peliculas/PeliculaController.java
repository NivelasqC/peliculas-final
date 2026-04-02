package com.duoc.peliculas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaRepository repository;

    // GET -> listar todas
    @GetMapping
    public List<Pelicula> getAll() {
        return repository.findAll();
    }

    // POST -> crear
    @PostMapping
    public Pelicula create(@RequestBody Pelicula pelicula) {
        return repository.save(pelicula);
    }

    // GET por ID
    @GetMapping("/{id}")
    public Pelicula getById(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        repository.deleteById(id);
    }
}