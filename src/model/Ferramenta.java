package model;

public class Ferramenta extends Produto{
	private String tipo;
	public Ferramenta(String nome, float valor, int quantidade, String tipo) {
		super(nome, valor, quantidade);
		this.tipo = tipo;
	}
	@Override
	public void exibir() {
		System.out.println("Nome: "+nome+" Valor: "+valor+" Qtd: "+quantidade+" Tipo: "+tipo);
		
	}
	@Override
	public String getNome() {
		// TODO Auto-generated method stub
		return nome;
	}

	
	

}
