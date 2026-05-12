package aps2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexaobd {

    // Dados usados para abrir a conexao com o banco MySQL.
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/aps";
    private static final String USUARIO = "root";
    private static final String SENHA = "123456";

    // Cria e devolve uma conexao pronta para ser usada nas consultas SQL.
    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            throw new RuntimeException("Erro na conexão: " + e.getMessage(), e);
        }
    }
}
