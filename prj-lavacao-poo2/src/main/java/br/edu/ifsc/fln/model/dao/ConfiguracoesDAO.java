package br.edu.ifsc.fln.model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConfiguracoesDAO {

    private Connection connection;

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public boolean alterarPontos(int pontos) {
        String sql = "UPDATE configuracoes_do_sistema SET pontos = ? WHERE id = 1";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, pontos);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public int buscarPontos() {
        String sql = "SELECT pontos FROM configuracoes_do_sistema WHERE id = 1";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet resultado = stmt.executeQuery();

            if (resultado.next()) {
                return resultado.getInt("pontos");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return 0;
    }
}