package br.edu.ifsuldeminas.clinica_veterinaria.cliente;

import br.edu.ifsuldeminas.clinica_veterinaria.endereco.DadosListagemEndereco;
import java.time.LocalDate;

public record DadosListagemCliente(Integer id, String nome, String sobrenome, String cpf, String contato, String genero, LocalDate dataNascimento, DadosListagemEndereco endereco) {
	public DadosListagemCliente(Cliente c) {
		this(c.getId(), c.getNome(), c.getSobrenome(), c.getCpf(), c.getContato(), c.getGenero(), c.getDataNascimento(), new DadosListagemEndereco(c.getEndereco()));
	}
}
