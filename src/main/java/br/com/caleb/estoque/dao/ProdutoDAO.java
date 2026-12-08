/**
 * Responsável pelo acesso e manipulação dos dados dos produtos
 * no banco de dados PostgreSQL.
 *
 * Implementa as operações CRUD:
 * - Create: cadastrar produtos.
 * - Read: listar produtos.
 * - Update: atualizar informações.
 * - Delete: excluir produtos.
 *
 * Utiliza JDBC, PreparedStatement e ResultSet para executar
 * comandos SQL e recuperar informações do banco.
 */
package br.com.caleb.estoque.dao;

import br.com.caleb.estoque.database.Conexao;
import br.com.caleb.estoque.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public void cadastrar(Produto produto) throws SQLException {

        String sql = """
                INSERT INTO produto (nome, descricao, preco, quantidade)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, produto.getNome());
            comando.setString(2, produto.getDescricao());
            comando.setBigDecimal(3, produto.getPreco());
            comando.setInt(4, produto.getQuantidade());

            comando.executeUpdate();
        }
    }

    public List<Produto> listarTodos() throws SQLException {

        String sql = "SELECT * FROM produto ORDER BY id";

        List<Produto> produtos = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Produto produto = new Produto(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("descricao"),
                        resultado.getBigDecimal("preco"),
                        resultado.getInt("quantidade")
                );

                produtos.add(produto);
            }
        }

        return produtos;
    }

    public boolean atualizar(Produto produto) throws SQLException {

        String sql = """
            UPDATE produto
            SET nome = ?,
                descricao = ?,
                preco = ?,
                quantidade = ?
            WHERE id = ?
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, produto.getNome());
            comando.setString(2, produto.getDescricao());
            comando.setBigDecimal(3, produto.getPreco());
            comando.setInt(4, produto.getQuantidade());
            comando.setInt(5, produto.getId());

            int linhasAfetadas = comando.executeUpdate();

            return linhasAfetadas > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {

        String sql = "DELETE FROM produto WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, id);

            int linhasAfetadas = comando.executeUpdate();

            return linhasAfetadas > 0;
        }
    }
}
