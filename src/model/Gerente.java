package model;

public class Gerente extends Funcionario {
	private String loja;

	public Gerente(int cpf, String nome, String email, float salario, String loja) {
		super(cpf, nome, email, salario);
		this.loja = loja;
	}
	@Override
	public String exibir() {
		return "Nome: "+nome+
				" CPF: "+cpf+
				" E-mail: "+email+
				" Salário: "+salario+
				" Loja: "+ loja;
		
	}
	public int getCPF() {
		return cpf;
	}

}
