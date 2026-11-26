package com.bhk.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhk.br.entities.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Long>{

}

