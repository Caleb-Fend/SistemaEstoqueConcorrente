package br.com.caleb.estoque.dao;

import br.com.caleb.estoque.database.Conexao;
import br.com.caleb.estoque.model.Movimentacao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoDAO {

    public List<Movimentacao> listarTodas() throws SQLException {

        String sql = """
                SELECT
                    m.id,
                    m.produto_id,
                    p.nome AS nome_produto,
                    m.tipo,
                    m.quantidade,
                    m.data_movimentacao
                FROM movimentacao m
                INNER JOIN produto p ON m.produto_id = p.id
                ORDER BY m.data_movimentacao DESC
                """;

        List<Movimentacao> movimentacoes = new ArrayList<>();

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Movimentacao movimentacao = new Movimentacao(
                        resultado.getInt("id"),
                        resultado.getInt("produto_id"),
                        resultado.getString("nome_produto"),
                        resultado.getString("tipo"),
                        resultado.getInt("quantidade"),
                        resultado.getTimestamp("data_movimentacao")
                                .toLocalDateTime()
                );

                movimentacoes.add(movimentacao);
            }
        }

        return movimentacoes;
    }
}
