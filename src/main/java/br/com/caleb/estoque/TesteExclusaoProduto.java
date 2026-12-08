package br.com.caleb.estoque;

import br.com.caleb.estoque.dao.ProdutoDAO;

import java.sql.SQLException;

public class TesteExclusaoProduto {

    public static void main(String[] args) {

        ProdutoDAO produtoDAO = new ProdutoDAO();

        int idProduto = 2;

        try {

            boolean excluido = produtoDAO.excluir(idProduto);

            if (excluido) {
                System.out.println("Produto excluído com sucesso!");
            } else {
                System.out.println("Produto não encontrado.");
            }

        } catch (SQLException e) {

            System.out.println("Erro ao excluir produto:");
            System.out.println(e.getMessage());

        }
    }
}
