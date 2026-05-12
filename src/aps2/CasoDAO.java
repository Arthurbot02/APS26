package aps2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CasoDAO {

    // Cadastra um caso usando os nomes escolhidos nos combos da tela.
    public void cadastrarCaso(String cidade, String doenca, String data, int quantidade) {
        String sql = "INSERT INTO casos (cidade_id, doenca_id, data, quantidade) "
                + "SELECT ci.id, d.id, ?, ? "
                + "FROM cidade ci, doenca d "
                + "WHERE ci.nome = ? AND d.nome = ?";
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = Conexaobd.conectar();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, data);
            stmt.setInt(2, quantidade);
            stmt.setString(3, cidade);
            stmt.setString(4, doenca);

            int linhas = stmt.executeUpdate();

            if (linhas == 0) {
                throw new RuntimeException("Cidade ou doenca nao encontrada no banco.");
            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao cadastrar caso: " + e.getMessage(), e);
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao fechar conexao: " + e.getMessage(), e);
            }
        }
    }
}
