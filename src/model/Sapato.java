package model;

public class Sapato extends Produto {
	private int tamanho;
	private String modelo;
	public Sapato(String nome, double valor, int quantidade, int tamanho, String modelo) {
		super(nome, valor, quantidade);
		this.tamanho = tamanho;
		this.modelo = modelo;
	}
	@Override
	public void exibir() {
		System.out.println("Nome: "+nome+" Valor: "+valor+" Qtd: "+quantidade+" Tamanho: "+tamanho+" Modelo: "+ modelo);
		
	}
	@Override
	public String getNome() {
		return nome;
	}
}
