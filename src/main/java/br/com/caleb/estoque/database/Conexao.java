package br.com.caleb.estoque.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Conexao {
    private static final String URL = "jdbc:postgresql://localhost:5432/estoque_db";
    private static final String USUARIO = System.getenv("DB_USER");
    private static final String SENHA = System.getenv("DB_PASSWORD");

    public static Connection conectar() throws SQLException{
        if (USUARIO == null || SENHA == null){
            throw new IllegalStateException("Configure as variáveis DB_USER e DB_PASSWORD.");
        }
        return DriverManager.getConnection(URL,USUARIO,SENHA);
    }
}