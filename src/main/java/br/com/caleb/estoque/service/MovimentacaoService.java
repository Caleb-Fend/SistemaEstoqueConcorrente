/**
 * Responsável por executar as regras de negócio relacionadas
 * às movimentações do estoque.
 *
 * Implementa o registro de entradas e vendas de produtos,
 * atualizando a quantidade disponível e registrando cada
 * operação na tabela de movimentações.
 *
 * Utiliza transações JDBC com commit() e rollback()
 * para garantir que a atualização do estoque e o registro
 * da movimentação sejam confirmados ou desfeitos em conjunto.
 *
 * Nas vendas, utiliza uma condição SQL para impedir que
 * a quantidade em estoque fique negativa, garantindo
 * consistência mesmo com operações concorrentes.
 */
package br.com.caleb.estoque.service;

import br.com.caleb.estoque.database.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MovimentacaoService {

    public boolean registrarVenda(int produtoId, int quantidade)
            throws SQLException {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero."
            );
        }

        String sqlAtualizar = """
                UPDATE produto
                SET quantidade = quantidade - ?
                WHERE id = ? AND quantidade >= ?
                """;

        String sqlMovimentacao = """
                INSERT INTO movimentacao (produto_id, tipo, quantidade)
                VALUES (?, 'VENDA', ?)
                """;

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try {
                int linhasAfetadas;

                try (PreparedStatement atualizar =
                             conexao.prepareStatement(sqlAtualizar)) {

                    atualizar.setInt(1, quantidade);
                    atualizar.setInt(2, produtoId);
                    atualizar.setInt(3, quantidade);

                    linhasAfetadas = atualizar.executeUpdate();
                }

                if (linhasAfetadas == 0) {
                    conexao.rollback();
                    return false;
                }

                try (PreparedStatement inserir =
                             conexao.prepareStatement(sqlMovimentacao)) {

                    inserir.setInt(1, produtoId);
                    inserir.setInt(2, quantidade);

                    inserir.executeUpdate();
                }

                conexao.commit();
                return true;

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    public boolean registrarEntrada(int produtoId, int quantidade)
            throws SQLException {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero."
            );
        }

        String sqlAtualizar = """
            UPDATE produto
            SET quantidade = quantidade + ?
            WHERE id = ?
            """;

        String sqlMovimentacao = """
            INSERT INTO movimentacao (produto_id, tipo, quantidade)
            VALUES (?, 'ENTRADA', ?)
            """;

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try {
                int linhasAfetadas;

                try (PreparedStatement atualizar =
                             conexao.prepareStatement(sqlAtualizar)) {

                    atualizar.setInt(1, quantidade);
                    atualizar.setInt(2, produtoId);

                    linhasAfetadas = atualizar.executeUpdate();
                }

                if (linhasAfetadas == 0) {
                    conexao.rollback();
                    return false;
                }

                try (PreparedStatement inserir =
                             conexao.prepareStatement(sqlMovimentacao)) {

                    inserir.setInt(1, produtoId);
                    inserir.setInt(2, quantidade);

                    inserir.executeUpdate();
                }

                conexao.commit();
                return true;

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }
}
