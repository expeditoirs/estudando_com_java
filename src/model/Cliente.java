package model;

import java.util.ArrayList;

public  class Cliente extends Pessoa{
	private ArrayList<Pedidos> pedidos = new ArrayList<Pedidos>();

	public Cliente(int cpf, String nome, String email, ArrayList<Pedidos> pedidos) {
		super(cpf, nome, email);
		this.pedidos = pedidos;
	}
	@Override
	public String exibir() {
		return "CPF: "+cpf+
				" Nome: "+nome+
				" E-mail: "+email+
				" Pedidos: "+pedidos;
		
	}
	public int getCPF() {
		return cpf;
	}
	
}
