package br.com.ebac.animal_service.controllers;

import br.com.ebac.animal_service.entidades.Animal;
import br.com.ebac.animal_service.repositorios.AnimalRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animais")
public class AnimalController {

    private final AnimalRepository repository;

    public AnimalController(AnimalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Animal> findAll() {
        return this.repository.findAll();
    }

    @PostMapping
    public Animal create(@RequestBody Animal animal) {
        return this.repository.save(animal);
    }

    @GetMapping("/not-adopted")
    public List<Animal> findNotAdopted() {
        return this.repository.findNotAdopted();
    }

    @GetMapping("/adopted")
    public List<Animal> findAdopted() {
        return this.repository.findAdopted();
    }
}
