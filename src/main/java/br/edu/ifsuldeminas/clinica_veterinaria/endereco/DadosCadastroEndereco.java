package br.edu.ifsuldeminas.clinica_veterinaria.endereco;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroEndereco(
	@NotBlank(message = "A rua deve ser informada")
	String rua, 
	@NotBlank 
	String numero, 
	
	@NotBlank 
	String bairro, 
	
	@NotBlank 
	String cidade, 
	
	@NotBlank 
	String estado) {

}

