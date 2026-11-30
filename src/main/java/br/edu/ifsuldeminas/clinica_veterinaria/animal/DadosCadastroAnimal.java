package br.edu.ifsuldeminas.clinica_veterinaria.animal;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

public record DadosCadastroAnimal(
	@NotBlank(message = "O nome deve ser informado")
	String nome,
	
	@NotBlank 
	String sobrenome,
	
	@NotBlank 
	String genero,
	
	@NotBlank 
	String rg,
	
	@NotBlank 
	Double peso,
	
	@NotBlank 
	String raca,
	
	@NotNull
	@Past
	LocalDate dataNascimento,
	
	@NotNull
	Integer idCliente
) { 

	
	
}
