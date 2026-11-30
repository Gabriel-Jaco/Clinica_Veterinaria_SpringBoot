package br.edu.ifsuldeminas.clinica_veterinaria.animal;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsuldeminas.clinica_veterinaria.animal.Animal;

public interface AnimalRepository extends JpaRepository<Animal, Integer>{ 

}
