package br.com.caleb.estoque;

import br.com.caleb.estoque.dao.ProdutoDAO;
import br.com.caleb.estoque.model.Produto;
import java.math.BigDecimal;
import java.sql.SQLException;

public class TesteCadastroProduto {

    public static void main(String[] args) {

        Produto produto = new Produto(
                "Notebook Dell",
                "Notebook Dell Inspiron",
                new BigDecimal("3500.00"),
                10
        );

        ProdutoDAO produtoDAO = new ProdutoDAO();

        try {

            produtoDAO.cadastrar(produto);

            System.out.println("Produto cadastrado com sucesso!");

        } catch (SQLException e) {

            System.out.println("Erro ao cadastrar produto:");
            System.out.println(e.getMessage());

        }
    }
}
