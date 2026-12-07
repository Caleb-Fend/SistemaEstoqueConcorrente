package br.com.caleb.estoque;

import br.com.caleb.estoque.database.Conexao;
import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) {
        try (Connection conexao = Conexao.conectar()) {
            System.out.println("Conexão com o PostgreSQL estabelecida com sucesso!");
            System.out.println("Banco de dados: " +
                    conexao.getCatalog());
            System.out.println("Conexão válida: " +
                    conexao.isValid(2));
        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco de dados:");
            System.out.println(e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());

        }
    }
}
