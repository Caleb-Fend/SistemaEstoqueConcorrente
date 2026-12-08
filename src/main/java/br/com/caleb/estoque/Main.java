/**
 * Classe principal da aplicação e ponto de entrada do sistema.
 *
 * Apresenta o menu interativo, recebe os dados informados
 * pelo usuário e direciona as solicitações para as classes
 * responsáveis por executar cada funcionalidade.
 *
 * Disponibiliza operações de cadastro, consulta, atualização,
 * exclusão, entrada, venda, simulação de vendas concorrentes
 * e consulta do histórico de movimentações.
 *
 * Também realiza a criação e inicialização das Threads
 * utilizadas na simulação de vendas simultâneas.
 */
package br.com.caleb.estoque;

import br.com.caleb.estoque.dao.ProdutoDAO;
import br.com.caleb.estoque.dao.MovimentacaoDAO;
import br.com.caleb.estoque.model.Produto;
import br.com.caleb.estoque.model.Movimentacao;
import br.com.caleb.estoque.service.MovimentacaoService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final ProdutoDAO produtoDAO = new ProdutoDAO();

    private static final MovimentacaoDAO movimentacaoDAO =
            new MovimentacaoDAO();

    private static final MovimentacaoService movimentacaoService =
            new MovimentacaoService();

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n========== SISTEMA DE CONTROLE DE ESTOQUE ==========");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Atualizar produto");
            System.out.println("4 - Excluir produto");
            System.out.println("5 - Registrar entrada");
            System.out.println("6 - Registrar venda");
            System.out.println("7 - Simular vendas concorrentes");
            System.out.println("8 - Consultar histórico de movimentações");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro();

            try {
                switch (opcao) {

                    case 1 -> cadastrarProduto();

                    case 2 -> listarProdutos();

                    case 3 -> atualizarProduto();

                    case 4 -> excluirProduto();

                    case 5 -> registrarEntrada();

                    case 6 -> registrarVenda();

                    case 7 -> simularVendasConcorrentes();

                    case 8 -> consultarHistorico();

                    case 0 -> System.out.println("Encerrando o sistema...");

                    default -> System.out.println("Opção inválida.");
                }

            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Dados inválidos: " + e.getMessage());
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void cadastrarProduto() throws SQLException {

        System.out.println("\n--- CADASTRO DE PRODUTO ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Preço: ");
        BigDecimal preco = lerDecimal();

        System.out.print("Quantidade: ");
        int quantidade = lerInteiro();

        Produto produto = new Produto(
                nome, descricao, preco, quantidade
        );

        produtoDAO.cadastrar(produto);

        System.out.println("Produto cadastrado com sucesso!");
    }

    private static void listarProdutos() throws SQLException {

        System.out.println("\n--- LISTA DE PRODUTOS ---");

        List<Produto> produtos = produtoDAO.listarTodos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }

    private static void atualizarProduto() throws SQLException {

        System.out.println("\n--- ATUALIZAÇÃO DE PRODUTO ---");

        System.out.print("ID do produto: ");
        int id = lerInteiro();

        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();

        System.out.print("Nova descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Novo preço: ");
        BigDecimal preco = lerDecimal();

        System.out.print("Nova quantidade: ");
        int quantidade = lerInteiro();

        Produto produto = new Produto(
                id, nome, descricao, preco, quantidade
        );

        boolean atualizado = produtoDAO.atualizar(produto);

        if (atualizado) {
            System.out.println("Produto atualizado com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    private static void excluirProduto() throws SQLException {

        System.out.println("\n--- EXCLUSÃO DE PRODUTO ---");

        System.out.print("ID do produto: ");
        int id = lerInteiro();

        boolean excluido = produtoDAO.excluir(id);

        if (excluido) {
            System.out.println("Produto excluído com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    private static void registrarEntrada() throws SQLException {

        System.out.println("\n--- ENTRADA DE ESTOQUE ---");

        System.out.print("ID do produto: ");
        int id = lerInteiro();

        System.out.print("Quantidade de entrada: ");
        int quantidade = lerInteiro();

        boolean sucesso = movimentacaoService.registrarEntrada(
                id, quantidade
        );

        if (sucesso) {
            System.out.println("Entrada registrada com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    private static void registrarVenda() throws SQLException {

        System.out.println("\n--- VENDA DE PRODUTO ---");

        System.out.print("ID do produto: ");
        int id = lerInteiro();

        System.out.print("Quantidade da venda: ");
        int quantidade = lerInteiro();

        boolean sucesso = movimentacaoService.registrarVenda(
                id, quantidade
        );

        if (sucesso) {
            System.out.println("Venda registrada com sucesso!");
        } else {
            System.out.println("Venda recusada: estoque insuficiente ou produto inexistente.");
        }
    }

    private static void simularVendasConcorrentes() {

        System.out.println("\n--- SIMULAÇÃO DE VENDAS CONCORRENTES ---");

        System.out.print("ID do produto: ");
        int id = lerInteiro();

        System.out.print("Quantidade da primeira venda: ");
        int quantidade1 = lerInteiro();

        System.out.print("Quantidade da segunda venda: ");
        int quantidade2 = lerInteiro();

        Thread usuario1 = new Thread(
                new TarefaVenda(id, quantidade1, "Usuário 1")
        );

        Thread usuario2 = new Thread(
                new TarefaVenda(id, quantidade2, "Usuário 2")
        );

        usuario1.start();
        usuario2.start();

        try {
            usuario1.join();
            usuario2.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Simulação interrompida.");
            return;
        }

        System.out.println("Simulação concluída!");
    }

    private static void consultarHistorico() throws SQLException {

        System.out.println("\n--- HISTÓRICO DE MOVIMENTAÇÕES ---");

        List<Movimentacao> movimentacoes =
                movimentacaoDAO.listarTodas();

        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }

        for (Movimentacao movimentacao : movimentacoes) {

            System.out.println(
                    "ID: " + movimentacao.getId()
                            + " | Produto: " + movimentacao.getNomeProduto()
                            + " | Tipo: " + movimentacao.getTipo()
                            + " | Quantidade: " + movimentacao.getQuantidade()
                            + " | Data: " + movimentacao.getDataMovimentacao()
                            .format(FORMATO_DATA)
            );
        }
    }

    private static int lerInteiro() {

        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.print("Digite um número inteiro válido: ");
            }
        }
    }

    private static BigDecimal lerDecimal() {

        while (true) {
            try {
                return new BigDecimal(
                        scanner.nextLine().replace(",", ".")
                );

            } catch (NumberFormatException e) {
                System.out.print("Digite um preço válido: ");
            }
        }
    }
}
