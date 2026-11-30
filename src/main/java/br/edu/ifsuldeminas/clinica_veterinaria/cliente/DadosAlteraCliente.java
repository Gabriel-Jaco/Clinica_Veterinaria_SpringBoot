package br.edu.ifsuldeminas.clinica_veterinaria.cliente;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

public record DadosAlteraCliente(

	@NotNull
	Integer id,
	String nome, 
	String sobrenome, 
	
	String cpf, 
	
	@Pattern(regexp = "\\d{8,9}")
	String contato,
	
	String genero, 
	
	@Past
	LocalDate dataNascimento,
	
	@NotNull
	Integer idEndereco
	) {
	
}
