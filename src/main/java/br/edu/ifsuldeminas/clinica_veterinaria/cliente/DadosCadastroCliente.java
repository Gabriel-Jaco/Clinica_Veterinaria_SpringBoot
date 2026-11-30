package br.edu.ifsuldeminas.clinica_veterinaria.cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;


public record DadosCadastroCliente(
	@NotBlank(message = "O nome deve ser informado")
	String nome,
	
	@NotBlank 
	String sobrenome,
	
	@NotBlank 
	String cpf,
	
	@NotBlank 
	@Pattern(regexp = "\\d{8,9}")
	String contato,

	@NotBlank 
	String genero,
	
	@NotNull
	@Past
	LocalDate dataNascimento,
	
	@NotNull
	Integer idEndereco
	) {

}
