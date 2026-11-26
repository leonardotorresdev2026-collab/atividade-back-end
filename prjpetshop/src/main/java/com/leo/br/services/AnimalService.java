package com.leo.br.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.leo.br.entities.Animal;
import com.leo.br.repositories.AnimalRepository;

@Service
public class AnimalService {

    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository repository) {
        this.animalRepository = repository;
    }

    public Animal getAnimalById(Long id) {
        return animalRepository.findById(id).orElse(null);
    }

    public List<Animal> getTodosAnimais() {
        return animalRepository.findAll();
    }

    public Animal salvarAnimal(Animal animal) {
        return animalRepository.save(animal);
    }

    public void deleteAnimal(Long id) {
        animalRepository.deleteById(id);
    }
}