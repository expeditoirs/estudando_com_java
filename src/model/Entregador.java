package model;

public class Entregador extends Funcionario{
	private int numeroEntregas;

	protected Entregador(int cpf, String nome, String email, float salario, int numeroEntregas) {
		super(cpf, nome, email, salario);
		this.numeroEntregas = numeroEntregas;
	}
	@Override
	public String exibir() {
		return "Nome: "+nome+
				" CPF: "+cpf+
				" E-mail: "+email+
				" Salário: "+salario+
				" Número de entregas: "+ numeroEntregas;
		
	}
	public int getCPF() {
		return cpf;
	}
	
}
