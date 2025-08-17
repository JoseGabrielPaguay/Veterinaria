package co.edu.uniquindio.trabajoveterinariatrue.viewController;

import co.edu.uniquindio.trabajoveterinariatrue.App;
import co.edu.uniquindio.trabajoveterinariatrue.controller.MascotasPropietarioController;
import co.edu.uniquindio.trabajoveterinariatrue.controller.RegistrosController;
import co.edu.uniquindio.trabajoveterinariatrue.model.EspecialidadVeterinaria;
import co.edu.uniquindio.trabajoveterinariatrue.model.Especie;
import co.edu.uniquindio.trabajoveterinariatrue.model.Propietario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.ResourceBundle;

public class RegistrosViewController {
    App app;
    RegistrosController registrosController= new RegistrosController();

    public void setApp(App app){
        this.app = app;
        registrosController.setVeterinaria(app.getVeterinaria());
    }


    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="btn_crearMascota"
    private Button btn_crearMascota; // Value injected by FXMLLoader

    @FXML // fx:id="btn_crearPersonal"
    private Button btn_crearPersonal; // Value injected by FXMLLoader

    @FXML // fx:id="btn_crearPropietario"
    private Button btn_crearPropietario; // Value injected by FXMLLoader

    @FXML // fx:id="btn_crearVeterinario"
    private Button btn_crearVeterinario; // Value injected by FXMLLoader

    @FXML // fx:id="btn_volverInicio"
    private Button btn_volverInicio; // Value injected by FXMLLoader

    @FXML // fx:id="cbx_especialidadVeterinario"
    private ComboBox<EspecialidadVeterinaria> cbx_especialidadVeterinario; // Value injected by FXMLLoader

    @FXML // fx:id="cbx_especieMascota"
    private ComboBox<Especie> cbx_especieMascota; // Value injected by FXMLLoader

    @FXML // fx:id="rootPane"
    private AnchorPane rootPane; // Value injected by FXMLLoader

    @FXML // fx:id="txt_cedulaPersonal"
    private TextField txt_cedulaPersonal; // Value injected by FXMLLoader

    @FXML // fx:id="txt_cedulaPropietario"
    private TextField txt_cedulaPropietario; // Value injected by FXMLLoader

    @FXML // fx:id="txt_cedulaVeterinario"
    private TextField txt_cedulaVeterinario; // Value injected by FXMLLoader

    @FXML // fx:id="txt_direecionPropietario"
    private TextField txt_direecionPropietario; // Value injected by FXMLLoader

    @FXML // fx:id="txt_edadMascota"
    private TextField txt_edadMascota; // Value injected by FXMLLoader

    @FXML // fx:id="txt_idMascota"
    private TextField txt_idMascota; // Value injected by FXMLLoader

    @FXML // fx:id="txt_nombreMascota"
    private TextField txt_nombreMascota; // Value injected by FXMLLoader

    @FXML // fx:id="txt_nombrePersonal"
    private TextField txt_nombrePersonal; // Value injected by FXMLLoader

    @FXML // fx:id="txt_nombrePropietario"
    private TextField txt_nombrePropietario; // Value injected by FXMLLoader

    @FXML // fx:id="txt_nombreVeterinario"
    private TextField txt_nombreVeterinario; // Value injected by FXMLLoader

    @FXML // fx:id="txt_numeroLicenciaVeterinario"
    private TextField txt_numeroLicenciaVeterinario; // Value injected by FXMLLoader

    @FXML // fx:id="txt_razaMascota"
    private TextField txt_razaMascota; // Value injected by FXMLLoader

    @FXML // fx:id="txt_telefonoPropietario"
    private TextField txt_telefonoPropietario; // Value injected by FXMLLoader

    @FXML // fx:id="txt_turnoPersonal"
    private TextField txt_turnoPersonal; // Value injected by FXMLLoader

    @FXML // fx:id="txt_idPropietarioMasc"
    private TextField txt_idPropietarioMasc; // Value injected by FXMLLoader

    @FXML
    void crearMascotaAction(ActionEvent event) {

        String nombre = txt_nombreMascota.getText();
        String edad = txt_edadMascota.getText();
        String raza = txt_razaMascota.getText();
        String idVeterinaria = txt_idMascota.getText();
        Especie especie =  cbx_especieMascota.getValue();
        String idPropietario = txt_idPropietarioMasc.getText();

        try{
            registrosController.registrarMascota(nombre,edad,raza,idVeterinaria, especie,idPropietario);
            mostrarAlerta("Mascota creado", Alert.AlertType.CONFIRMATION);
        } catch (Exception e) {
            mostrarAlerta(e.getMessage(), Alert.AlertType.ERROR);
            throw new RuntimeException(e);
        }
    }

    @FXML
    void crearPersonalAction(ActionEvent event) {
        String nombre = txt_nombrePersonal.getText();
        String cedula = txt_cedulaPersonal.getText();
        String turno = txt_turnoPersonal.getText();

        try{
            registrosController.registrarPersonal(nombre,cedula, turno);
            mostrarAlerta("Personal creado", Alert.AlertType.CONFIRMATION);
        } catch (Exception e) {
            mostrarAlerta(e.getMessage(), Alert.AlertType.ERROR);
            throw new RuntimeException(e);
        }
    }
    @FXML
    void crearPropietarioAction(ActionEvent event) {

        String nombre = txt_nombrePropietario.getText();
        String cedula = txt_cedulaPropietario.getText();
        String telefono = txt_telefonoPropietario.getText();
        String direccion = txt_direecionPropietario.getText();

        try{
            registrosController.registrarPropietario(nombre,cedula,telefono,direccion);
            mostrarAlerta("Propietario creado", Alert.AlertType.CONFIRMATION);
        } catch (Exception e) {
            mostrarAlerta(e.getMessage(), Alert.AlertType.ERROR);
            throw new RuntimeException(e);
        }
    }
    @FXML
    void crearVeterinarioAction(ActionEvent event) {

        String nombre = txt_nombreVeterinario.getText();
        String cedula = txt_cedulaVeterinario.getText();
        EspecialidadVeterinaria  especialidad = cbx_especialidadVeterinario.getValue();
        String numeroLicencia = txt_numeroLicenciaVeterinario.getText();

        try{
            registrosController.registrarVeterinario(nombre,cedula,especialidad,numeroLicencia);
            mostrarAlerta("Veterinario creado", Alert.AlertType.CONFIRMATION);
        } catch (Exception e) {
            mostrarAlerta(e.getMessage(), Alert.AlertType.ERROR);
            throw new RuntimeException(e);
        }
    }

    @FXML
    void openInicioView(ActionEvent event) {
        app.openViewInicio();
    }


    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        observableListEspecies = FXCollections.observableArrayList();
        cbx_especieMascota.setItems(observableListEspecies);
        observableListEspecialidades = FXCollections.observableArrayList();
        cbx_especialidadVeterinario.setItems(observableListEspecialidades);

    }

    private ObservableList<Especie> observableListEspecies;
    private ObservableList<EspecialidadVeterinaria> observableListEspecialidades;

    public void inicializar(){
        cargarEspecies();
        cargarEspecialidades();
    }

    public void cargarEspecies() {
        LinkedList<Especie> listaEspecies = registrosController.especiesAElegir();
        cbx_especieMascota.getItems().clear();
        observableListEspecies.setAll(listaEspecies);
    }
    public void cargarEspecialidades() {
        LinkedList<EspecialidadVeterinaria> lista = registrosController.especialidadesAElegir();
        cbx_especialidadVeterinario.getItems().clear();
        observableListEspecialidades.setAll(lista);
    }

    // Método para mostrar alertas
    public void mostrarAlerta(String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }


}
