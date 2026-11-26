package com.leo.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.leo.br.entities.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long>{

}
