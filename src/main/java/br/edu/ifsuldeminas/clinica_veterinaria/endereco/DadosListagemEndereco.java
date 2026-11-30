package br.edu.ifsuldeminas.clinica_veterinaria.endereco;

public record DadosListagemEndereco(Integer id, String rua, String numero, String bairro, String cidade, String estado ) {
	public DadosListagemEndereco(Endereco e) {
		this(e.getId(), e.getRua(), e.getNumero(), e.getBairro(), e.getCidade(), e.getEstado());
	}
}
