package co.edu.uniquindio.trabajoveterinariatrue.viewController;

import co.edu.uniquindio.trabajoveterinariatrue.App;
import co.edu.uniquindio.trabajoveterinariatrue.controller.HistorialMascotaController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class HistorialMascotaViewController {
    App app;
    HistorialMascotaController historialMascotaController = new HistorialMascotaController();

    public void setApp(App app){
        this.app = app;
        historialMascotaController.setVeterinaria(app.getVeterinaria());
    }

    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="btn_buscarHisorialMascota"
    private Button btn_buscarHisorialMascota; // Value injected by FXMLLoader

    @FXML // fx:id="btn_volverInicio"
    private Button btn_volverInicio; // Value injected by FXMLLoader

    @FXML // fx:id="column_diagnosticoConsulta"
    private TableColumn<?, ?> column_diagnosticoConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="column_fechaConsulta"
    private TableColumn<?, ?> column_fechaConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="column_horaConsulta"
    private TableColumn<?, ?> column_horaConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="column_motivoConsulta"
    private TableColumn<?, ?> column_motivoConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="column_tratamientoConsulta"
    private TableColumn<?, ?> column_tratamientoConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="column_veterinarioConsulta"
    private TableColumn<?, ?> column_veterinarioConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="lbl_nombreMascota"
    private Label lbl_nombreMascota; // Value injected by FXMLLoader

    @FXML // fx:id="tbl_historial"
    private TableView<?> tbl_historial; // Value injected by FXMLLoader

    @FXML // fx:id="txt_idMascota"
    private TextField txt_idMascota; // Value injected by FXMLLoader

    @FXML
    void buscarHistorialMascotaAction(ActionEvent event) {

    }

    @FXML
    void openInicioView(ActionEvent event) {
        app.openViewInicio();

    }

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        assert btn_buscarHisorialMascota != null : "fx:id=\"btn_buscarHisorialMascota\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert btn_volverInicio != null : "fx:id=\"btn_volverInicio\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert column_diagnosticoConsulta != null : "fx:id=\"column_diagnosticoConsulta\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert column_fechaConsulta != null : "fx:id=\"column_fechaConsulta\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert column_horaConsulta != null : "fx:id=\"column_horaConsulta\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert column_motivoConsulta != null : "fx:id=\"column_motivoConsulta\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert column_tratamientoConsulta != null : "fx:id=\"column_tratamientoConsulta\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert column_veterinarioConsulta != null : "fx:id=\"column_veterinarioConsulta\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert lbl_nombreMascota != null : "fx:id=\"lbl_nombreMascota\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert tbl_historial != null : "fx:id=\"tbl_historial\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
        assert txt_idMascota != null : "fx:id=\"txt_idMascota\" was not injected: check your FXML file 'historialMascotaView.fxml'.";
    }
}
