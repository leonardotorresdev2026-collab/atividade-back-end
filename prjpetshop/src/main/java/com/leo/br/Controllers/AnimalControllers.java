package com.leo.br.Controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.leo.br.entities.Animal;
import com.leo.br.services.AnimalService;

@RestController
@RequestMapping("/animais")
public class AnimalControllers {

    private final AnimalService animaiservice;

    public AnimalControllers(AnimalService animaiservice) {
        this.animaiservice = animaiservice;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Animal> getAnimal(@PathVariable Long id) {
        Animal animal = animaiservice.getAnimalById(id);

        if (animal != null) {
            return ResponseEntity.ok(animal);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public List<Animal> getAllAnimais() {
        return animaiservice.getTodosAnimais();
    }

    @PostMapping("/create")
    public Animal createAnimal(
            @RequestParam("name") String name,
            @RequestParam("type") String type,
            @RequestParam("idade") Double idade,
            @RequestParam("raça") String raça,
            @RequestParam("sex") String sex,
            @RequestParam("tutorName") String tutorName,
            @RequestParam("thumbnail") MultipartFile thumbnail) throws IOException {

        byte[] imageBytes = thumbnail.getBytes();

        Animal animal = new Animal();
        animal.setName(name);
        animal.setType(type);
        animal.setIdade(idade);
        animal.setRaça(raça);
        animal.setSex(sex);
        animal.setTutorName(tutorName);
        animal.setThumbnail(imageBytes);

        return animaiservice.salvarAnimal(animal);
    }
}