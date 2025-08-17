package co.edu.uniquindio.trabajoveterinariatrue.viewController;

import co.edu.uniquindio.trabajoveterinariatrue.App;
import co.edu.uniquindio.trabajoveterinariatrue.controller.AgendarCitasController;
import co.edu.uniquindio.trabajoveterinariatrue.controller.InicioController;
import co.edu.uniquindio.trabajoveterinariatrue.model.Mascota;
import co.edu.uniquindio.trabajoveterinariatrue.model.Veterinario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import java.util.LinkedList;
import java.net.URL;
import java.util.ResourceBundle;

public class AgendarCitasViewController {
    App app;
    AgendarCitasController agendarCitasController = new AgendarCitasController();

    public void setApp(App app){
        this.app = app;
        agendarCitasController.setVeterinaria(app.getVeterinaria());
    }



    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="btn_agendarConsulta"
    private Button btn_agendarConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="btn_volverInicio"
    private Button btn_volverInicio; // Value injected by FXMLLoader

    @FXML // fx:id="cbx_veterinarioConsulta"
    private ComboBox<Veterinario> cbx_veterinarioConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="txt_dagnosticoConsulta"
    private TextField txt_dagnosticoConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="txt_diaCita"
    private TextField txt_diaCita; // Value injected by FXMLLoader

    @FXML // fx:id="txt_horaCita"
    private TextField txt_horaCita; // Value injected by FXMLLoader

    @FXML // fx:id="txt_idMascotaConsulta"
    private TextField txt_idMascotaConsulta; // Value injected by FXMLLoader

    @FXML // fx:id="txt_motivoConsulta"
    private TextField txt_motivoConsulta; // Value injected by FXMLLoader

    @FXML
    void agendarConsultaAction(ActionEvent event) {
        String fecha = txt_diaCita.getText();
        String hora = txt_horaCita.getText();
        String motivo = txt_motivoConsulta.getText();
        String idMascota = txt_idMascotaConsulta.getText();
        String diagnostico = txt_dagnosticoConsulta.getText();
        Veterinario veterinario = cbx_veterinarioConsulta.getValue();


        try{
            agendarCitasController.registrarConsulta( fecha, hora, idMascota,  veterinario,  motivo,  diagnostico);
            mostrarAlerta("Consulta creado", Alert.AlertType.CONFIRMATION);
        } catch (Exception e) {
            mostrarAlerta(e.getMessage(), Alert.AlertType.ERROR);
            throw new RuntimeException(e);
        }
    }

    @FXML
    void openInicioView(ActionEvent event) {
        app.openViewInicio();
    }

    private ObservableList<Veterinario> listaObservableVeterinarios;

    @FXML
    public void initialize() {
        listaObservableVeterinarios = FXCollections.observableArrayList();
        cbx_veterinarioConsulta.setItems(listaObservableVeterinarios);

    }

    public void cargarVeterinarios() {
        LinkedList<Veterinario> lista = agendarCitasController.obtenerVeterinarios();
        listaObservableVeterinarios.setAll(lista);
    }
    public void inicializar(){
        cargarVeterinarios();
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
