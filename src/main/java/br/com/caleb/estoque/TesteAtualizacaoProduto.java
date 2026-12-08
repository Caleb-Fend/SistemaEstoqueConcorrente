package br.com.caleb.estoque;

import br.com.caleb.estoque.dao.ProdutoDAO;
import br.com.caleb.estoque.model.Produto;

import java.math.BigDecimal;
import java.sql.SQLException;

public class TesteAtualizacaoProduto {

    public static void main(String[] args) {

        ProdutoDAO produtoDAO = new ProdutoDAO();

        Produto produto = new Produto(
                1,
                "Notebook Dell Inspiron",
                "Notebook Dell atualizado",
                new BigDecimal("3200.00"),
                8
        );

        try {

            boolean atualizado = produtoDAO.atualizar(produto);

            if (atualizado) {
                System.out.println("Produto atualizado com sucesso!");
            } else {
                System.out.println("Produto não encontrado.");
            }

        } catch (SQLException e) {

            System.out.println("Erro ao atualizar produto:");
            System.out.println(e.getMessage());

        }
    }
}
