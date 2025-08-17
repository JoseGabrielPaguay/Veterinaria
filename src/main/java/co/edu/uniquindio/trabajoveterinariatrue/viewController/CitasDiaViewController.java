package co.edu.uniquindio.trabajoveterinariatrue.viewController;

import co.edu.uniquindio.trabajoveterinariatrue.App;
import co.edu.uniquindio.trabajoveterinariatrue.controller.CitasDiaController;
import co.edu.uniquindio.trabajoveterinariatrue.controller.InicioController;
import co.edu.uniquindio.trabajoveterinariatrue.model.Cita;
import co.edu.uniquindio.trabajoveterinariatrue.model.Consulta;
import co.edu.uniquindio.trabajoveterinariatrue.model.Mascota;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.net.URL;
import java.util.LinkedList;
import java.util.ResourceBundle;

public class CitasDiaViewController {
    App app;
    CitasDiaController citasDiaController = new CitasDiaController();

    public void setApp(App app){
        this.app = app;
        citasDiaController.setVeterinaria(app.getVeterinaria());
    }



    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    @FXML // fx:id="btn_buscarCitasDia"
    private Button btn_buscarCitasDia; // Value injected by FXMLLoader

    @FXML // fx:id="btn_volverInicio"
    private Button btn_volverInicio; // Value injected by FXMLLoader

    @FXML // fx:id="column_fechaCita"
    private TableColumn<Consulta, String> column_fechaCita; // Value injected by FXMLLoader

    @FXML // fx:id="column_horaCita"
    private TableColumn<Consulta, String> column_horaCita; // Value injected by FXMLLoader

    @FXML // fx:id="column_lugarCita"
    private TableColumn<Consulta, String> column_lugarCita; // Value injected by FXMLLoader

    @FXML // fx:id="column_mascotaCita"
    private TableColumn<Consulta, String> column_mascotaCita; // Value injected by FXMLLoader

    @FXML // fx:id="column_motivoCita"
    private TableColumn<Consulta, String> column_motivoCita; // Value injected by FXMLLoader

    @FXML // fx:id="column_veterinarioCita"
    private TableColumn<Consulta, String> column_veterinarioCita; // Value injected by FXMLLoader

    @FXML // fx:id="tbl_citasDia"
    private TableView<Consulta> tbl_citasDia; // Value injected by FXMLLoader

    @FXML // fx:id="txt_diaCitas"
    private TextField txt_diaCitas; // Value injected by FXMLLoader

    @FXML
    void buscarCitasDiaAction(ActionEvent event) {
        String diaCita = txt_diaCitas.getText();

        try {
            LinkedList<Consulta> consultas = citasDiaController.obtenerCitasDia(diaCita);
            cargarCitas(consultas);
            mostrarAlerta("Citas del día cargadas correctamente", Alert.AlertType.CONFIRMATION);
        } catch (Exception e) {
            mostrarAlerta(e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    void openInicioView(ActionEvent event) {
        app.openViewInicio();
    }

    private ObservableList<Consulta> observableList;



    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        column_fechaCita.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFecha()));
        column_horaCita.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getHora()));
        column_lugarCita.setCellValueFactory(cellData -> new SimpleStringProperty("Cra 14 #15N-73"));
        column_mascotaCita.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMascota().getNombre()));
        column_veterinarioCita.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getVeterinario().getNombre()));
        column_motivoCita.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMotivo()));

        observableList = FXCollections.observableArrayList();
        tbl_citasDia.setItems(observableList);


    }

    public void cargarCitas(LinkedList<Consulta> consultas) {
        System.out.println("Se cargaron " + consultas.size() + " consultas");
        for (Consulta c : consultas) {
            System.out.println(c.getFecha() + " - " + c.getHora());
        }
        observableList.setAll(consultas);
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
