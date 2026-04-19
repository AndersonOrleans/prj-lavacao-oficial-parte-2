package br.edu.ifsc.fln.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class FXMLAnchorPaneConfiguracoesPontosDialogController implements Initializable {

    @FXML
    private Button btCancelar;

    @FXML
    private Button btConfirmar;

    @FXML
    private TextField tfPontos;

    private Stage dialogStage;
    private boolean btConfirmarClicked = false;
    private int pontos;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tfPontos.requestFocus();
    }

    public boolean isBtConfirmarClicked() {
        return btConfirmarClicked;
    }

    public void setBtConfirmarClicked(boolean btConfirmarClicked) {
        this.btConfirmarClicked = btConfirmarClicked;
    }

    public Stage getDialogStage() {
        return dialogStage;
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public int getPontos() {
        return pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
        this.tfPontos.setText(String.valueOf(pontos));
    }

    @FXML
    public void handleBtConfirmar() {
        if (validarEntradaDeDados()) {
            pontos = Integer.parseInt(tfPontos.getText());
            btConfirmarClicked = true;
            dialogStage.close();
        }
    }

    @FXML
    public void handleBtCancelar() {
        dialogStage.close();
    }

    private boolean validarEntradaDeDados() {
        String errorMessage = "";

        if (this.tfPontos.getText() == null || this.tfPontos.getText().isEmpty()) {
            errorMessage += "Pontos inválido.\nVocê deve preencher o valor dos pontos.\n";
        } else {
            try {
                Integer.parseInt(tfPontos.getText());
            } catch (NumberFormatException e) {
                errorMessage += "Pontos inválido.\nDigite um número inteiro.\n";
            }
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro na configuração");
            alert.setHeaderText("Corrija os campos inválidos!");
            alert.setContentText(errorMessage);
            alert.show();
            return false;
        }
    }
}