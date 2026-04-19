package app;

import model.BaseDados;
import model.Celular;
import model.Cliente;

public class App {

    public static void main(String[] args) {

        BaseDados bd = new BaseDados();

        System.out.println("\n===== BASE INICIAL =====");
        bd.exibirPessoas();
        bd.exibirProdutos();

        // CREATE (ADICIONAR)
        System.out.println("\n===== ADICIONANDO =====");

        Cliente novaPessoa = new Cliente(99999999, "Maria", "maria@gmail.com", null);
        boolean addPessoa = bd.adicionarPessoa(novaPessoa);
        System.out.println("Pessoa adicionada? " + addPessoa);

        Celular novoProduto = new Celular("Samsung A15", 999.99, 5, "preto", 2024);
        boolean addProduto = bd.adicionarProduto(novoProduto);
        System.out.println("Produto adicionado? " + addProduto);

        // Tentando duplicado
        System.out.println("Tentando adicionar pessoa duplicada:");
        System.out.println(bd.adicionarPessoa(novaPessoa));

        
        // READ (BUSCAR)
        
        System.out.println("\n===== BUSCANDO =====");

        bd.buscarPessoaPorCpf(144456133);
        bd.buscarProdutoPorNome("Nokia");

        // UPDATE (ATUALIZAR)
        System.out.println("\n===== ATUALIZANDO =====");

        Cliente pessoaAtualizada = new Cliente(99999999, "Maria Silva", "maria@gmail.com", null);
        boolean updatePessoa = bd.atualizarPessoa(99999999, pessoaAtualizada);
        System.out.println("Pessoa atualizada? " + updatePessoa);

        Celular produtoAtualizado = new Celular("Samsung A15", 1200.00, 10, "preto", 2025);
        boolean updateProduto = bd.atualizarProduto("Samsung A15", produtoAtualizado);
        System.out.println("Produto atualizado? " + updateProduto);

        // DELETE (REMOVER)
        System.out.println("\n===== REMOVENDO =====");

        boolean removePessoa = bd.removerPessoa(99999999);
        System.out.println("Pessoa removida? " + removePessoa);

        boolean removeProduto = bd.removerProduto("Samsung A15");
        System.out.println("Produto removido? " + removeProduto);

        // BASE FINAL
        System.out.println("\n===== BASE FINAL =====");
        bd.exibirPessoas();
        bd.exibirProdutos();
    }
}