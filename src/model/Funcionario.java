package model;

public abstract class Funcionario extends Pessoa {
    protected float salario;

    protected Funcionario(int cpf, String nome, String email, float salario) {
        super(cpf, nome, email);
        this.salario = salario;
    }
}
