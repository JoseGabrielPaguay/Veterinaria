package co.edu.uniquindio.trabajoveterinariatrue.viewController;

import co.edu.uniquindio.trabajoveterinariatrue.App;
import co.edu.uniquindio.trabajoveterinariatrue.controller.InicioController;
import co.edu.uniquindio.trabajoveterinariatrue.controller.MascotasPropietarioController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class MascotasPropietarioViewController {
    App app;
    MascotasPropietarioController mascotasPropietarioController= new MascotasPropietarioController();

    public void setApp(App app){
        this.app = app;
        mascotasPropietarioController.setVeterinaria(app.getVeterinaria());
    }


    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="btn_buscarMascotasPropietario"
    private Button btn_buscarMascotasPropietario; // Value injected by FXMLLoader

    @FXML // fx:id="btn_volverInicio"
    private Button btn_volverInicio; // Value injected by FXMLLoader

    @FXML // fx:id="column_especieMascota"
    private TableColumn<?, ?> column_especieMascota; // Value injected by FXMLLoader

    @FXML // fx:id="column_idMascota"
    private TableColumn<?, ?> column_idMascota; // Value injected by FXMLLoader

    @FXML // fx:id="column_nombreMascota"
    private TableColumn<?, ?> column_nombreMascota; // Value injected by FXMLLoader

    @FXML // fx:id="column_razaMascota"
    private TableColumn<?, ?> column_razaMascota; // Value injected by FXMLLoader

    @FXML // fx:id="tbl_mascotasPropietario"
    private TableView<?> tbl_mascotasPropietario; // Value injected by FXMLLoader

    @FXML // fx:id="txt_cedulaPropietario"
    private TextField txt_cedulaPropietario; // Value injected by FXMLLoader

    @FXML
    void buscarCitasDiaAction(ActionEvent event) {

    }

    @FXML
    void openInicioView(ActionEvent event) {
        app.openViewInicio();

    }

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        assert btn_buscarMascotasPropietario != null : "fx:id=\"btn_buscarMascotasPropietario\" was not injected: check your FXML file 'mascotasPropietarioView.fxml'.";
        assert btn_volverInicio != null : "fx:id=\"btn_volverInicio\" was not injected: check your FXML file 'mascotasPropietarioView.fxml'.";
        assert column_especieMascota != null : "fx:id=\"column_especieMascota\" was not injected: check your FXML file 'mascotasPropietarioView.fxml'.";
        assert column_idMascota != null : "fx:id=\"column_idMascota\" was not injected: check your FXML file 'mascotasPropietarioView.fxml'.";
        assert column_nombreMascota != null : "fx:id=\"column_nombreMascota\" was not injected: check your FXML file 'mascotasPropietarioView.fxml'.";
        assert column_razaMascota != null : "fx:id=\"column_razaMascota\" was not injected: check your FXML file 'mascotasPropietarioView.fxml'.";
        assert tbl_mascotasPropietario != null : "fx:id=\"tbl_mascotasPropietario\" was not injected: check your FXML file 'mascotasPropietarioView.fxml'.";
        assert txt_cedulaPropietario != null : "fx:id=\"txt_cedulaPropietario\" was not injected: check your FXML file 'mascotasPropietarioView.fxml'.";

    }
}
