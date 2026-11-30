package br.edu.ifsuldeminas.clinica_veterinaria.cliente;

import java.time.LocalDate;

import br.edu.ifsuldeminas.clinica_veterinaria.endereco.Endereco;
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
@Table(name = "cliente")
public class Cliente {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Integer id;
		private String nome;
		private String sobrenome;
		private String cpf;
		private String contato;
		private String genero;
		
		@Column(name = "data_nasc")
		private LocalDate dataNascimento;
		
		@ManyToOne
		private Endereco endereco;
		
		public Cliente (DadosCadastroCliente dados, Endereco ende) {
			this.nome = dados.nome();
			this.sobrenome = dados.sobrenome();
			this.cpf = dados.cpf();
			this.contato = dados.contato();
			this.genero = dados.genero();
			this.dataNascimento = dados.dataNascimento();
			this.endereco = ende;
		}
		
		public void atualiza(DadosAlteraCliente dados, Endereco ende) {
			if (dados.nome()!= null)
				this.nome = dados.nome();
			
			if (dados.sobrenome()!= null)
				this.sobrenome = dados.sobrenome();
			
			if (dados.cpf()!= null)
				this.cpf = dados.cpf();
			
			if (dados.contato()!= null)
				this.contato = dados.contato();
			
			if (dados.genero()!= null)
				this.genero = dados.genero();
			
			if (dados.dataNascimento()!= null)
				this.dataNascimento = dados.dataNascimento();
			
			if (ende != null)
				this.endereco = ende;
		}
		
		

		

}
