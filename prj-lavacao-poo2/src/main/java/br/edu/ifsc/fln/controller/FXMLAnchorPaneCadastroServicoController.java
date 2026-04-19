
package br.edu.ifsc.fln.controller;

import br.edu.ifsc.fln.model.dao.ServicoDAO;
import br.edu.ifsc.fln.model.database.Database;
import br.edu.ifsc.fln.model.database.DatabaseFactory;
import br.edu.ifsc.fln.model.domain.Servico;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.List;
import java.util.ResourceBundle;

/**
 * FXML Controller class
 *
 * @author mpisc
 */
public class FXMLAnchorPaneCadastroServicoController implements Initializable {

    @FXML
    private Button btAlterar;

    @FXML
    private Button btExcluir;

    @FXML
    private Button btInserir;

    @FXML
    private Label lbServicoDescricao;

    @FXML
    private Label lbServicoId;

    @FXML
    private Label lbServicoValor;

    @FXML
    private Label lbPontos;

    @FXML
    private TableColumn<Servico, String> tableColumnServicoDescricao;

    @FXML
    private TableView<Servico> tableViewServicos;


    private List<Servico> listaServicoes;
    private ObservableList<Servico> observableListServicoes;
    
    private final Database database = DatabaseFactory.getDatabase("mysql");
    private final Connection connection = database.conectar();
    private final ServicoDAO ServicoDAO = new ServicoDAO();
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ServicoDAO.setConnection(connection);
        carregarTableViewServico();
        
        tableViewServicos.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> selecionarItemTableViewServicoes(newValue));
    }     
    
    public void carregarTableViewServico() {
        tableColumnServicoDescricao.setCellValueFactory(new PropertyValueFactory<>("Descricao"));
        
        listaServicoes = ServicoDAO.listar();
        
        observableListServicoes = FXCollections.observableArrayList(listaServicoes);
        tableViewServicos.setItems(observableListServicoes);
    }
    
    public void selecionarItemTableViewServicoes(Servico Servico) {
        if (Servico != null) {
            lbServicoId.setText(String.valueOf(Servico.getId())); 
            lbServicoDescricao.setText(Servico.getDescricao());
            lbServicoValor.setText(String.valueOf(Servico.getValor()));
            lbPontos.setText(String.valueOf(Servico.getPontos()));
        } else {
            lbServicoId.setText("");
            lbServicoDescricao.setText("");
            lbServicoValor.setText("");
            lbPontos.setText("");
        }
        
    }
    
    @FXML
    public void handleBtInserir() throws IOException {
        Servico Servico = new Servico();
        boolean btConfirmarClicked = showFXMLAnchorPaneCadastroServicoDialog(Servico);
        if (btConfirmarClicked) {
            ServicoDAO.inserir(Servico);
            carregarTableViewServico();
        }
    }
    
    @FXML 
    public void handleBtAlterar() throws IOException {
        Servico Servico = tableViewServicos.getSelectionModel().getSelectedItem();
        if (Servico != null) {
            boolean btConfirmarClicked = showFXMLAnchorPaneCadastroServicoDialog(Servico);
            if (btConfirmarClicked) {
                ServicoDAO.alterar(Servico);
                carregarTableViewServico();
                tableViewServicos.refresh();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Esta operação requer a seleção \nde uma Servico na tabela ao lado");
            alert.show();
        }
    }
    
    @FXML
    public void handleBtExcluir() throws IOException {
        Servico Servico = tableViewServicos.getSelectionModel().getSelectedItem();
        if (Servico != null) {
            ServicoDAO.remover(Servico);
            carregarTableViewServico();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Esta operação requer a seleção \nde uma Servico na tabela ao lado");
            alert.show();
        }
    }

    private boolean showFXMLAnchorPaneCadastroServicoDialog(Servico Servico) throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(FXMLAnchorPaneCadastroServicoController.class.getResource("/view/FXMLAnchorPaneCadastroServicoDialog.fxml"));
        AnchorPane page = (AnchorPane) loader.load();

        //criação de um estágio de diálogo (StageDialog)
        Stage dialogStage = new Stage();
        dialogStage.setTitle("Cadastro de Servico");
        Scene scene = new Scene(page);
        dialogStage.setScene(scene);

        //enviando o obejto Servico para o controller
        FXMLAnchorPaneCadastroServicoDialogController controller = loader.getController();
        controller.setDialogStage(dialogStage);
        controller.setServico(Servico);

        //apresenta o diálogo e aguarda a confirmação do usuário
        dialogStage.showAndWait();

        return controller.isBtConfirmarClicked();
    }
    
}
