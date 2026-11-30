package br.edu.ifsuldeminas.clinica_veterinaria.animal;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

public record DadosAlterarAnimal(
	@NotNull
	Integer id, 
	String nome,
	String sobrenome,
	String genero,
	String rg,
	Double peso,
	String raca,
	
	@Past
	LocalDate dataNascimento,
	
	@NotNull
	Integer idCliente
	
	) {
}
