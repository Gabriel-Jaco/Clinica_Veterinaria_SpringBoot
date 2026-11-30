package br.edu.ifsuldeminas.clinica_veterinaria.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifsuldeminas.clinica_veterinaria.cliente.Cliente;
import br.edu.ifsuldeminas.clinica_veterinaria.cliente.ClienteRepository;
import br.edu.ifsuldeminas.clinica_veterinaria.cliente.DadosAlteraCliente;
import br.edu.ifsuldeminas.clinica_veterinaria.cliente.DadosCadastroCliente;
import br.edu.ifsuldeminas.clinica_veterinaria.cliente.DadosListagemCliente;
import br.edu.ifsuldeminas.clinica_veterinaria.endereco.Endereco;
import br.edu.ifsuldeminas.clinica_veterinaria.endereco.EnderecoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;


@RestController
@RequestMapping("cliente")
public class ClienteController {
	
	@Autowired
	private ClienteRepository clienterepository;

	@Autowired
	private EnderecoRepository enderecoRepository;
	
	//Cadastrar
	@PostMapping
	@Transactional
	public void cadastrar(@RequestBody @Valid DadosCadastroCliente dados) {
		System.out.println(dados);
		Endereco ende = this.enderecoRepository.getReferenceById(dados.idEndereco()); // managed
		Cliente c = new Cliente(dados, ende);
		this.clienterepository.save(c);
	}
	
	//Listar
	@GetMapping
	public Page<DadosListagemCliente> listar(Pageable paginacao) {
		return this.clienterepository.findAll(paginacao).map(DadosListagemCliente::new);
	}
	
	//Alterar
	@PutMapping
	@Transactional
	public void alterar(@RequestBody @Valid DadosAlteraCliente dados) {
		Cliente clie = this.clienterepository.getReferenceById(dados.id()); // managed
		Endereco ende = this.enderecoRepository.getReferenceById(dados.idEndereco()); // managed
		clie.atualiza(dados, ende);
	}
	
	//Excluir
	@DeleteMapping("/{id}") // http://localhost:8081/contato/2
	@Transactional
	public void remover(@PathVariable Integer id) {
		this.clienterepository.deleteById(id);
	}
	
	
	
	
}
