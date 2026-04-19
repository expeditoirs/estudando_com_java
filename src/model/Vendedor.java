package model;

public class Vendedor extends Funcionario {
	private int numeroVendas;
	
	public Vendedor(int cpf, String nome, String email, float salario, int numeroVendas) {
		super(cpf, nome, email, salario);
		this.numeroVendas = numeroVendas;
	}
	@Override
	public String exibir() {
	    return "Nome: " + nome +
	           " CPF: " + cpf +
	           " E-mail: " + email +
	           " Salário: " + salario +
	           " Número de vendas: " + numeroVendas;
	}
	public int getCPF() {
		return cpf;
	}

}
