package model;

import java.util.ArrayList;

public class Pedidos {
	private ArrayList<Produto> produtos = new ArrayList<Produto>();

	public Pedidos(ArrayList<Produto> produtos) {
		this.produtos = produtos;
	}
	public void exibir() {
		for (Produto i : produtos) {
			i.exibir();
			
		}
	}

}
