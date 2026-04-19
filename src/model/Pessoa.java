package model;
public abstract class Pessoa {
    protected int cpf;
    protected String nome;
    protected String email;

    public Pessoa(int cpf, String nome, String email) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
    }

    public abstract String exibir();

	protected abstract int getCPF();
}