package br.edu.ifsuldeminas.clinica_veterinaria.animal;

import java.time.LocalDate;

import br.edu.ifsuldeminas.clinica_veterinaria.cliente.DadosListagemCliente;

public record DadosListagemAnimal(Integer id ,String nome, String sobrenome, String genero, String rg, Double peso, String raca, LocalDate dataNascimento, DadosListagemCliente cliente) {
	public DadosListagemAnimal(Animal a) {
		this(
				a.getId(), 
				a.getNome(), 
				a.getSobrenome(), 
				a.getGenero(), 
				a.getRg(), 
				a.getPeso(),
				a.getRaca(), 
				a.getDataNascimento(), 
				new DadosListagemCliente(a.getCliente()));

	}
}
