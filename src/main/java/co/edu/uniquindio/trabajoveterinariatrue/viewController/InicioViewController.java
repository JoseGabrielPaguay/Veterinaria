package co.edu.uniquindio.trabajoveterinariatrue.viewController;

import co.edu.uniquindio.trabajoveterinariatrue.App;
import co.edu.uniquindio.trabajoveterinariatrue.controller.InicioController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class InicioViewController {
    App app;
    InicioController inicioController = new InicioController();

    public void setApp(App app){
        this.app = app;
        inicioController.setVeterinaria(app.getVeterinaria());
    }



    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="btn_agendarCitas"
    private Button btn_agendarCitas; // Value injected by FXMLLoader

    @FXML // fx:id="btn_citasDia"
    private Button btn_citasDia; // Value injected by FXMLLoader

    @FXML // fx:id="btn_historialMascota"
    private Button btn_historialMascota; // Value injected by FXMLLoader

    @FXML // fx:id="btn_mascotasPropietario"
    private Button btn_mascotasPropietario; // Value injected by FXMLLoader

    @FXML // fx:id="btn_registros"
    private Button btn_registros; // Value injected by FXMLLoader

    @FXML
    void openAgendarCitasViewAction(ActionEvent event) {
        app.openViewAgendarCitas();

    }

    @FXML
    void openCitasDiaViewAction(ActionEvent event) {
        app.openViewCitasDia();

    }

    @FXML
    void openHistorialMascotaViewAction(ActionEvent event) {
        app.openViewHistorialMascota();

    }

    @FXML
    void openMascotasPropietarioAction(ActionEvent event) {
        app.openViewMascotasPropietario();

    }

    @FXML
    void openRegistrosViewAction(ActionEvent event) {
        app.openViewRegistros();
    }

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        assert btn_agendarCitas != null : "fx:id=\"btn_agendarCitas\" was not injected: check your FXML file 'inicioView.fxml'.";
        assert btn_citasDia != null : "fx:id=\"btn_citasDia\" was not injected: check your FXML file 'inicioView.fxml'.";
        assert btn_historialMascota != null : "fx:id=\"btn_historialMascota\" was not injected: check your FXML file 'inicioView.fxml'.";
        assert btn_mascotasPropietario != null : "fx:id=\"btn_mascotasPropietario\" was not injected: check your FXML file 'inicioView.fxml'.";
        assert btn_registros != null : "fx:id=\"btn_registros\" was not injected: check your FXML file 'inicioView.fxml'.";

    }
}
