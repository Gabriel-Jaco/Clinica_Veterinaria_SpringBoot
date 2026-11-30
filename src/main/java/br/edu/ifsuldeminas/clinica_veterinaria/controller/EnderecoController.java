package br.edu.ifsuldeminas.clinica_veterinaria.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.ifsuldeminas.clinica_veterinaria.endereco.DadosAlterarEndereco;
import br.edu.ifsuldeminas.clinica_veterinaria.endereco.DadosCadastroEndereco;
import br.edu.ifsuldeminas.clinica_veterinaria.endereco.DadosListagemEndereco;
import br.edu.ifsuldeminas.clinica_veterinaria.endereco.Endereco;
import br.edu.ifsuldeminas.clinica_veterinaria.endereco.EnderecoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;



@RestController
@RequestMapping("endereco")
public class EnderecoController {

	@Autowired
	private EnderecoRepository repository;
	
	//cadastrar
	@PostMapping
	@Transactional
	public void cadastrar(@RequestBody @Valid DadosCadastroEndereco dados) {
		System.out.println(dados);
		Endereco e = new Endereco(dados);
		this.repository.save(e);
		
	}
	
	//listar
	@GetMapping
	public Page<DadosListagemEndereco> listar(Pageable paginacao){
		return this.repository.findAll(paginacao).map(DadosListagemEndereco::new);
	}
	
	//alterar
	@PutMapping
	@Transactional
	public void alterar(@RequestBody @Valid DadosAlterarEndereco dados) {
		Endereco ende = this.repository.getReferenceById(dados.id());
		ende.atualiza(dados);
	}
	
	
	//delete
	@DeleteMapping("/{id}")
	@Transactional
	public void remover(@PathVariable Integer id) {
		this.repository.deleteById(id);
	}
}
