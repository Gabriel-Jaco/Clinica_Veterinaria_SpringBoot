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

import br.edu.ifsuldeminas.clinica_veterinaria.animal.Animal;
import br.edu.ifsuldeminas.clinica_veterinaria.animal.AnimalRepository;
import br.edu.ifsuldeminas.clinica_veterinaria.animal.DadosAlterarAnimal;
import br.edu.ifsuldeminas.clinica_veterinaria.animal.DadosCadastroAnimal;
import br.edu.ifsuldeminas.clinica_veterinaria.animal.DadosListagemAnimal;
import br.edu.ifsuldeminas.clinica_veterinaria.cliente.Cliente;
import br.edu.ifsuldeminas.clinica_veterinaria.cliente.ClienteRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("animal")
public class AnimalController {
	
	@Autowired
	private ClienteRepository clienterepository;

	@Autowired
	private AnimalRepository animalRepository;
	
	//Cadastrar
	@PostMapping
	@Transactional
	public void cadastrar(@RequestBody DadosCadastroAnimal dados) {
		System.out.println(dados);
		Cliente clie = this.clienterepository.getReferenceById(dados.idCliente()); // managed
		Animal a = new Animal(dados, clie);
		this.animalRepository.save(a);
	}
	
	//Listar
	@GetMapping
	public Page<DadosListagemAnimal> listar(Pageable paginacao){
		return this.animalRepository.findAll(paginacao).map(DadosListagemAnimal :: new);	
	}
	
	//Alterar
	@PutMapping
	@Transactional
	public void alterar(@RequestBody @Valid DadosAlterarAnimal dados) {
		Animal ani = this.animalRepository.getReferenceById(dados.id());
		Cliente clie = this.clienterepository.getReferenceById(dados.idCliente());
		ani.atualiza(dados, clie);
	}
	
	//Excluir
	@DeleteMapping("/{id}")
	@Transactional
	public void remover(@PathVariable Integer id) {
		this.animalRepository.deleteById(id);
	}
	
}
