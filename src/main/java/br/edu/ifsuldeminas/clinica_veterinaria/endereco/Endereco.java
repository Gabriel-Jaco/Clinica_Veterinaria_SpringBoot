package br.edu.ifsuldeminas.clinica_veterinaria.endereco;

//import br.edu.ifsul.agenda.endereco.DadosAlterarContato;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "endereco")
public class Endereco {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String rua;
	private String numero;
	private String bairro;
	private String cidade;
	private String estado;
	
	public Endereco(DadosCadastroEndereco dados) {
		this.rua = dados.rua();
		this.numero = dados.numero();
		this.bairro = dados.bairro();
		this.cidade = dados.cidade();
		this.estado = dados.estado();
	}
	public void atualiza(DadosAlterarEndereco dados) {
		if (dados.rua()!= null) {
			this.rua = dados.rua();
		}
		if (dados.numero()!= null) {
			this.numero = dados.numero();
		}
		if (dados.bairro()!= null) {
			this.bairro = dados.bairro();
		}
		if (dados.cidade()!= null) {
			this.cidade = dados.cidade();
		}
		if (dados.estado()!= null) {
			this.estado = dados.estado();
		}
		
	}
	
}
