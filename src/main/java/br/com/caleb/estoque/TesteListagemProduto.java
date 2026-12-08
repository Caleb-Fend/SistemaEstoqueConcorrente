package br.com.caleb.estoque;

import br.com.caleb.estoque.dao.ProdutoDAO;
import br.com.caleb.estoque.model.Produto;
import java.sql.SQLException;
import java.util.List;

public class TesteListagemProduto {

    public static void main(String[] args) {

        ProdutoDAO produtoDAO = new ProdutoDAO();

        try {

            List<Produto> produtos = produtoDAO.listarTodos();

            if (produtos.isEmpty()) {
                System.out.println("Nenhum produto cadastrado.");
            } else {

                System.out.println("===== PRODUTOS CADASTRADOS =====");

                for (Produto produto : produtos) {
                    System.out.println(produto);
                }
            }

        } catch (SQLException e) {

            System.out.println("Erro ao consultar produtos:");
            System.out.println(e.getMessage());

        }
    }
}
