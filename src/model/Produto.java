package model;

public abstract class Produto {
	protected String nome;
	protected double valor;
	protected int quantidade;
	public Produto(String nome, double valor, int quantidade) {
		this.nome = nome;
		this.valor = valor;
		this.quantidade = quantidade;
	}
	public abstract void exibir();
	
	public abstract String getNome();
	
	
	
}
