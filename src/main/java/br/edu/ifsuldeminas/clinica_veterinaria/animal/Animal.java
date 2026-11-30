package br.edu.ifsuldeminas.clinica_veterinaria.animal;

import java.time.LocalDate;

import br.edu.ifsuldeminas.clinica_veterinaria.cliente.Cliente;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString


@Entity
@Table(name = "animal")
public class Animal {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nome;
	private String sobrenome;
	private String genero;
	private String rg;
	private Double peso;
	private String raca;
	
	@Column(name = "data_nasc")
	private LocalDate dataNascimento;
	
	@ManyToOne
	private Cliente cliente;
	
	public Animal (DadosCadastroAnimal dados, Cliente clie) {
		this.nome = dados.nome();
		this.sobrenome = dados.sobrenome();
		this.genero = dados.genero();
		this.rg = dados.rg();
		this.peso = dados.peso();
		this.raca = dados.raca();
		this.dataNascimento = dados.dataNascimento();
		this.cliente = clie;
	}
	
	public void atualiza(DadosAlterarAnimal dados, Cliente clie) {
		if (dados.nome()!= null)
			this.nome = dados.nome();
		
		if (dados.sobrenome()!= null)
			this.sobrenome = dados.sobrenome();
		
		if (dados.genero()!= null)
			this.genero = dados.genero();
		
		if (dados.rg()!= null)
			this.rg = dados.rg();
		
		if (dados.peso()!= null)
			this.peso = dados.peso();
		
		if (dados.raca()!= null)
			this.raca = dados.raca();
		
		if (dados.dataNascimento()!= null)
			this.dataNascimento = dados.dataNascimento();
		
		if (clie != null)
			this.cliente = clie;
	}
	
}
