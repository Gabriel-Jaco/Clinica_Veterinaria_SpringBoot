package br.edu.ifsuldeminas.clinica_veterinaria.endereco;

import jakarta.validation.constraints.NotNull;

public record DadosAlterarEndereco(
	@NotNull
	Integer id, 
	String rua, 
	String numero, 
	String bairro,
	String cidade,
	String estado
	) {

}
