package br.edu.ifsc.fln.model.dao; // Define o pacote da classe (organização do projeto)

import br.edu.ifsc.fln.model.domain.Marca;

import java.sql.Connection; // Conexão com o banco
import java.sql.PreparedStatement; // Executa SQL com parâmetros (?)
import java.sql.ResultSet; // Guarda resultado de SELECT
import java.sql.SQLException; // Trata erros de banco
import java.util.ArrayList; // Lista dinâmica
import java.util.List; // Interface de lista
import java.util.logging.Level; // Nível de log (erro)
import java.util.logging.Logger; // Exibe erros no console

public class MarcaDAO { // Classe responsável por acessar a tabela Marca no banco

    private Connection connection; // Guarda a conexão com o banco

    public Connection getConnection() { // Método para obter a conexão
        return connection; // Retorna a conexão
    }

    public void setConnection(Connection connection) { // Método para definir a conexão
        this.connection = connection; // Atribui a conexão recebida
    }

    public boolean inserir(Marca Marca) { // Método para inserir uma nova Marca
        String sql = "INSERT INTO Marca(nome) VALUES(?)"; // Comando SQL
        try {
            PreparedStatement stmt = connection.prepareStatement(sql); // Prepara o SQL
            stmt.setString(1, Marca.getNome()); // Substitui o ? pelo nome da Marca
            stmt.execute(); // Executa o INSERT
            return true; // Retorna sucesso
        } catch (SQLException ex) { // Se der erro
            Logger.getLogger(MarcaDAO.class.getName()).log(Level.SEVERE, null, ex); // Mostra erro
            return false; // Retorna falha
        }
    }

    public boolean alterar(Marca Marca) { // Método para atualizar uma Marca
        String sql = "UPDATE Marca SET nome=? WHERE id=?"; // SQL de update
        try {
            PreparedStatement stmt = connection.prepareStatement(sql); // Prepara o SQL
            stmt.setString(1, Marca.getNome()); // Define o novo nome
            stmt.setInt(2, Marca.getId()); // Define o id da Marca
            stmt.execute(); // Executa o update
            return true; // Sucesso
        } catch (SQLException ex) { // Se der erro
            Logger.getLogger(MarcaDAO.class.getName()).log(Level.SEVERE, null, ex); // Mostra erro
            return false; // Falha
        }
    }

    public boolean remover(Marca Marca) { // Método para deletar uma Marca
        String sql = "DELETE FROM Marca WHERE id=?"; // SQL de delete
        try {
            PreparedStatement stmt = connection.prepareStatement(sql); // Prepara SQL
            stmt.setInt(1, Marca.getId()); // Define o id a ser removido
            stmt.execute(); // Executa o delete
            return true; // Sucesso
        } catch (SQLException ex) { // Se der erro
            Logger.getLogger(MarcaDAO.class.getName()).log(Level.SEVERE, null, ex); // Mostra erro
            return false; // Falha
        }
    }

    public List<Marca> listar() { // Método para listar todas as Marcaes
        String sql = "SELECT * FROM Marca"; // SQL de consulta
        List<Marca> retorno = new ArrayList<>(); // Cria lista vazia
        try {
            PreparedStatement stmt = connection.prepareStatement(sql); // Prepara SQL
            ResultSet resultado = stmt.executeQuery(); // Executa SELECT

            while (resultado.next()) { // Enquanto houver resultado
                Marca Marca = new Marca(); // Cria objeto Marca
                Marca.setId(resultado.getInt("id")); // Pega id do banco
                Marca.setNome(resultado.getString("nome")); // Pega nome do banco
                retorno.add(Marca); // Adiciona na lista
            }

        } catch (SQLException ex) { // Se der erro
            Logger.getLogger(MarcaDAO.class.getName()).log(Level.SEVERE, null, ex); // Mostra erro
        }
        return retorno; // Retorna lista de Marcaes
    }

    public Marca buscar(Marca Marca) { // Método que recebe um objeto Marca
        Marca retorno = buscar(Marca.getId()); // Chama o método buscar por id
        return retorno; // Retorna a Marca encontrada
    }

    public Marca buscar(int id) { // Método que busca uma Marca pelo id
        String sql = "SELECT * FROM Marca WHERE id=?"; // SQL com filtro
        Marca retorno = new Marca(); // Cria objeto vazio
        try {
            PreparedStatement stmt = connection.prepareStatement(sql); // Prepara SQL
            stmt.setInt(1, id); // Define o id
            ResultSet resultado = stmt.executeQuery(); // Executa SELECT

            if (resultado.next()) { // Se encontrou resultado
                retorno.setId(resultado.getInt("id")); // Pega id
                retorno.setNome(resultado.getString("nome")); // Pega nome
            }

        } catch (SQLException ex) { // Se der erro
            Logger.getLogger(MarcaDAO.class.getName()).log(Level.SEVERE, null, ex); // Mostra erro
        }
        return retorno; // Retorna a Marca
    }
}