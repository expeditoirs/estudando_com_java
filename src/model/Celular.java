package model;

public class Celular extends Produto {
	private String modelo;
	private int ano;
	public Celular(String nome, double valor, int quantidade, String modelo, int ano) {
		super(nome, valor, quantidade);
		this.modelo = modelo;
		this.ano = ano;
	}
	@Override
	public void exibir() {
		System.out.println("Nome: "+nome+" Valor: "+valor+" Qtd: "+quantidade+" Ano do modelo: "+ano+" Modelo: "+ modelo);
		
	}
	@Override
	public String getNome() {
		return nome;
	}

}
