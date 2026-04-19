package br.edu.ifsc.fln.controller;

import br.edu.ifsc.fln.model.dao.ConfiguracoesDAO;
import br.edu.ifsc.fln.model.database.Database;
import br.edu.ifsc.fln.model.database.DatabaseFactory;
import br.edu.ifsc.fln.model.domain.Servico;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;

public class FXMLAnchorPaneConfiguracoesController implements Initializable {

    @FXML
    private Button btAlterarPontos;

    @FXML
    private Label lbPontosAtual;

    private final Database database = DatabaseFactory.getDatabase("mysql");
    private final Connection connection = database.conectar();
    private final ConfiguracoesDAO configuracoesDAO = new ConfiguracoesDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configuracoesDAO.setConnection(connection);

        int pontos = configuracoesDAO.buscarPontos();
        Servico.setPontos(pontos);
        lbPontosAtual.setText(String.valueOf(pontos));
    }

    // 🔹 BOTÃO (igual ao professor)
    @FXML
    public void handleBtAlterarPontos(ActionEvent event) throws IOException {

        boolean confirmou = showFXMLAnchorPaneConfiguracoesPontosDialog();
        if (confirmou) {

            int novoValor = Servico.getPontos();
            boolean salvou = configuracoesDAO.alterarPontos(novoValor);

            if (salvou) {
                lbPontosAtual.setText(String.valueOf(novoValor));
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro ao salvar");
                alert.setHeaderText("Não foi possível salvar os pontos no banco.");
                alert.setContentText("Verifique se existe o registro com id = 1 na tabela configuracoes_do_sistema.");
                alert.show();
            }
        }
    }


    private boolean showFXMLAnchorPaneConfiguracoesPontosDialog() throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("/view/FXMLAnchorPaneConfiguracoesPontosDialog.fxml"));

        AnchorPane page = loader.load();

        Stage dialogStage = new Stage();
        dialogStage.setTitle("Alterar Pontos");
        Scene scene = new Scene(page);
        dialogStage.setScene(scene);

        FXMLAnchorPaneConfiguracoesPontosDialogController controller = loader.getController();
        controller.setDialogStage(dialogStage);
        controller.setPontos(Servico.getPontos());

        dialogStage.showAndWait();

        if (controller.isBtConfirmarClicked()) {
            Servico.setPontos(controller.getPontos());
        }

        return controller.isBtConfirmarClicked();
    }
}