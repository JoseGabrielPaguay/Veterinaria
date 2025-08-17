package co.edu.uniquindio.trabajoveterinariatrue;

import co.edu.uniquindio.trabajoveterinariatrue.model.*;
import co.edu.uniquindio.trabajoveterinariatrue.viewController.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    private Stage primaryStage;
    Veterinaria veterinaria = new Veterinaria("Peluditos");


    public Veterinaria getVeterinaria() {
        return veterinaria;
    }
    public App() {
        // Inicializar datos de prueba
        inicializarDatosPrueba();
    }

    private void inicializarDatosPrueba() {
        try {
            // Crear propietarios de prueba
            Propietario propietario1 = new Propietario("Juan Pérez", "123456789", "3001234567", "Calle 123 #45-67");
            Propietario propietario2 = new Propietario("María García", "987654321", "3007654321", "Carrera 78 #90-12");

            // Crear veterinarios de prueba
            Veterinario veterinario1 = new Veterinario("Dr. Carlos López", "111111111", EspecialidadVeterinaria.ANIMALES_PEQUENIOS, "LIC001");
            Veterinario veterinario2 = new Veterinario("Dra. Ana Martínez", "222222222", EspecialidadVeterinaria.ANIMALES_EXOTICOS, "LIC002");

            // Crear mascotas de prueba
            Mascota mascota1 = new Mascota("Luna", "3 años", "Golden Retriever", "M001", Especie.PERRO, propietario1);
            Mascota mascota2 = new Mascota("Mittens", "2 años", "Siamés", "M002", Especie.GATO, propietario2);
            Mascota mascota3 = new Mascota("Rocky", "5 años", "Pastor Alemán", "M003", Especie.PERRO, propietario1);

            // Crear consultas de prueba
            Consulta consulta1 = new Consulta("15/12/2024", "09:00", mascota1, veterinario1, "Vacunación anual", "Aplicada vacuna triple felina");
            Consulta consulta2 = new Consulta("15/12/2024", "10:30", mascota2, veterinario2, "Revisión general", "Mascota en buen estado");
            Consulta consulta3 = new Consulta("16/12/2024", "14:00", mascota3, veterinario1, "Esterilización", "Programada para próxima semana");
            Consulta consulta4 = new Consulta("15/12/2024", "16:00", mascota1, veterinario2, "Control post-vacunación", "Sin reacciones adversas");

            // Agregar a la veterinaria
            veterinaria.registrarPropietario(propietario1);
            veterinaria.registrarPropietario(propietario2);
            veterinaria.registrarVeterinario(veterinario1.getNombre(), veterinario1.getCedula(), veterinario1.getEspecialidad(), veterinario1.getNumeroLicencia());
            veterinaria.registrarVeterinario(veterinario2.getNombre(), veterinario2.getCedula(), veterinario2.getEspecialidad(), veterinario2.getNumeroLicencia());
            veterinaria.registrarMascota(mascota1.getNombre(), mascota1.getEdad(), mascota1.getRaza(), mascota1.getIdVeterinaria(), mascota1.getEspecie(), mascota1.getPropietario().getCedula());
            veterinaria.registrarMascota(mascota2.getNombre(), mascota2.getEdad(), mascota2.getRaza(), mascota2.getIdVeterinaria(), mascota2.getEspecie(), mascota2.getPropietario().getCedula());
            veterinaria.registrarMascota(mascota3.getNombre(), mascota3.getEdad(), mascota3.getRaza(), mascota3.getIdVeterinaria(), mascota3.getEspecie(), mascota3.getPropietario().getCedula());

            // Agregar consultas directamente a la lista
            veterinaria.getConsultas().add(consulta1);
            veterinaria.getConsultas().add(consulta2);
            veterinaria.getConsultas().add(consulta3);
            veterinaria.getConsultas().add(consulta4);

        } catch (Exception e) {
            System.err.println("Error al inicializar datos de prueba: " + e.getMessage());
        }
    }

    @Override
    public void start(Stage stage) throws IOException {
        this.primaryStage = stage;
        this.primaryStage.setTitle("Inicio");
        openViewInicio();

    }
    public void openViewInicio() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("inicioView.fxml"));
            javafx.scene.layout.AnchorPane rootLayout = (javafx.scene.layout.AnchorPane) loader.load();
            InicioViewController inicioViewController = loader.getController();
            inicioViewController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void openViewRegistros() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("registrosView.fxml"));
            javafx.scene.layout.AnchorPane rootLayout = (javafx.scene.layout.AnchorPane) loader.load();
            RegistrosViewController registrosViewController = loader.getController();
            registrosViewController.setApp(this);
            registrosViewController.inicializar();

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void openViewHistorialMascota() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("historialMascotaView.fxml"));
            javafx.scene.layout.AnchorPane rootLayout = (javafx.scene.layout.AnchorPane) loader.load();
            HistorialMascotaViewController historialMascotaViewController = loader.getController();
            historialMascotaViewController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void openViewCitasDia() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("citasDiaView.fxml"));
            javafx.scene.layout.AnchorPane rootLayout = (javafx.scene.layout.AnchorPane) loader.load();
            CitasDiaViewController citasDiaViewController = loader.getController();
            citasDiaViewController.setApp(this);
            

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void openViewAgendarCitas() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("agendarCitasView.fxml"));
            javafx.scene.layout.AnchorPane rootLayout = (javafx.scene.layout.AnchorPane) loader.load();
            AgendarCitasViewController agendarCitasViewController = loader.getController();
            agendarCitasViewController.setApp(this);
            agendarCitasViewController.inicializar();

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void openViewMascotasPropietario() {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(App.class.getResource("mascotasPropietarioView.fxml"));
            javafx.scene.layout.AnchorPane rootLayout = (javafx.scene.layout.AnchorPane) loader.load();
            MascotasPropietarioViewController mascotasPropietarioViewController = loader.getController();
            mascotasPropietarioViewController.setApp(this);


            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        launch(args);
    }
}
