package model;

import java.util.ArrayList;

public class BaseDados {
	private ArrayList<Produto> produtos = new ArrayList<Produto>();
	private ArrayList<Pessoa> pessoas = new ArrayList<Pessoa>();

	private void carregarBase() {
		pessoas.add(new Cliente(00232323, "Seu João", "seujoao@gmail.com", null));
		pessoas.add(new Vendedor(144456133, "Expedito", "expedito@gmail.com", 1521, 10));
		pessoas.add(new Gerente(121333331, "Carlos", "carlos@gmail.com", 2430, "Custodia Magazine"));
		pessoas.add(new Entregador(33232323, "Tiago", "tiago@gmail.com", 1800, 15));
		produtos.add(new Sapato("Sapato Nyke", 199.99, 10, 0, "azul"));
		produtos.add(new Celular("Nokia", 1200.65, 10, "azul", 2025));
		produtos.add(new Ferramenta("Catraca da sulana dianteira", 20, 34, "inox"));
	}
	public BaseDados() {
		carregarBase();
	}
	public void exibirPessoas() {
		for (Pessoa pessoa : pessoas) {
			System.out.println(pessoa.exibir());
		}
	}
	public void exibirProdutos() {
		for (Produto produto : produtos) {
			produto.exibir();

		}
	}
	public Pessoa buscarPessoaPorCpf(int cpf) {
		for (Pessoa pessoa : pessoas) {
			if (pessoa.getCPF() == cpf) {
				return pessoa;
			}
		}
		return null;
	}
	public Produto buscarProdutoPorNome(String nome) {
		for (Produto produto : produtos) {
			if (produto.getNome().equalsIgnoreCase(nome)) {
				return produto;
			}

		}
		return null;
	}
	// CREATE - adicionar pessoa
	public boolean adicionarPessoa(Pessoa pessoa) {
		if (pessoa == null) {
			return false;
		}

		if (buscarPessoaPorCpf(pessoa.getCPF()) != null) {
			return false;
		}

		return pessoas.add(pessoa);
	}

	// CREATE - adicionar produto
	public boolean adicionarProduto(Produto produto) {
		if (produto == null || produto.getNome() == null || produto.getNome().trim().equals("")) {
			return false;
		}

		if (buscarProdutoPorNome(produto.getNome()) != null) {
			return false;
		}

		return produtos.add(produto);
	}

	// DELETE - remover pessoa
	public boolean removerPessoa(int cpf) {
		Pessoa pessoaEncontrada = buscarPessoaPorCpf(cpf);

		if (pessoaEncontrada == null) {
			return false;
		}

		return pessoas.remove(pessoaEncontrada);
	}

	// DELETE - remover produto
	public boolean removerProduto(String nome) {
		Produto produtoEncontrado = buscarProdutoPorNome(nome);

		if (produtoEncontrado == null) {
			return false;
		}

		return produtos.remove(produtoEncontrado);
	}

	// UPDATE - atualizar pessoa
	public boolean atualizarPessoa(int cpf, Pessoa novaPessoa) {
		if (novaPessoa == null) {
			return false;
		}

		Pessoa pessoaEncontrada = buscarPessoaPorCpf(cpf);

		if (pessoaEncontrada == null) {
			return false;
		}

		// se trocar o CPF, não pode repetir outro já existente
		if (novaPessoa.getCPF() != cpf && buscarPessoaPorCpf(novaPessoa.getCPF()) != null) {
			return false;
		}

		int indice = pessoas.indexOf(pessoaEncontrada);

		if (indice == -1) {
			return false;
		}

		pessoas.set(indice, novaPessoa);
		return true;
	}

	// UPDATE - atualizar produto
	public boolean atualizarProduto(String nomeAtual, Produto novoProduto) {
		if (novoProduto == null || novoProduto.getNome() == null || novoProduto.getNome().trim().equals("")) {
			return false;
		}

		Produto produtoEncontrado = buscarProdutoPorNome(nomeAtual);

		if (produtoEncontrado == null) {
			return false;
		}

		// se trocar o nome, não pode repetir outro já existente
		if (!novoProduto.getNome().equalsIgnoreCase(nomeAtual)
				&& buscarProdutoPorNome(novoProduto.getNome()) != null) {
			return false;
		}

		int indice = produtos.indexOf(produtoEncontrado);

		if (indice == -1) {
			return false;
		}

		produtos.set(indice, novoProduto);
		return true;
	}
}
