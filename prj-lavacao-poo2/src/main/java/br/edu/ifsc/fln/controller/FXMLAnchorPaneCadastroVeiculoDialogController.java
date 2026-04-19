package br.edu.ifsc.fln.controller;

import br.edu.ifsc.fln.model.domain.Veiculo;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;


public class FXMLAnchorPaneCadastroVeiculoDialogController implements Initializable {

    @FXML
    private Button btCancelar;

    @FXML
    private Button btConfirmar;

    @FXML
    private ChoiceBox<?> cbCor;

    @FXML
    private ChoiceBox<?> cbDono;

    @FXML
    private ChoiceBox<?> cbMarca;

    @FXML
    private ChoiceBox<?> cbModelo;

    @FXML
    private TextField tfPlaca;

    @FXML
    private TextArea txaObservacoes;

    private Stage dialogStage;
    private boolean btConfirmarClicked = false;
    private Veiculo Veiculo;
    
   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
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

    public Veiculo getVeiculo() {
        return Veiculo;
    }

    public void setVeiculo(Veiculo Veiculo) {
        this.Veiculo = Veiculo;
        if (Veiculo.getId() != 0) {
            this.tfPlaca.setText(Veiculo.getPlaca());
            this.txaObservacoes.setText(Veiculo.getObservacoes());
        }
    }
    

    @FXML
    public void handleBtConfirmar() {
        if (validarEntradaDeDados()) {
            Veiculo.setPlaca(tfPlaca.getText());
            Veiculo.setObservacoes(txaObservacoes.getText());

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
        if (this.tfPlaca.getText() == null || this.tfPlaca.getText().length() == 0) {
            errorMessage += "Placa inválido.\n Você deve preencher o Placa da Veiculo\n";
        }
        
        if (errorMessage.length() == 0) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro no cadastro");
            alert.setHeaderText("Veiculorija os campos inválidos!");
            alert.setContentText(errorMessage);
            alert.show();
            return false;
        }
    }
    
}
