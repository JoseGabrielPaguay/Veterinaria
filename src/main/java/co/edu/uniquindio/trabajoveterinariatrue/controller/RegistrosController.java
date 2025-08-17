package co.edu.uniquindio.trabajoveterinariatrue.controller;

import co.edu.uniquindio.trabajoveterinariatrue.model.EspecialidadVeterinaria;
import co.edu.uniquindio.trabajoveterinariatrue.model.Especie;
import co.edu.uniquindio.trabajoveterinariatrue.model.Propietario;
import co.edu.uniquindio.trabajoveterinariatrue.model.Veterinaria;

import java.time.LocalDate;
import java.util.LinkedList;

public class RegistrosController {
    Veterinaria veterinaria;

    public void setVeterinaria(Veterinaria veterinaria){
        this.veterinaria = veterinaria;
    }

    public void registrarMascota(String nombre, String edad, String raza, String idVeterinaria, Especie especie, String idPropietario){
        try{
            veterinaria.registrarMascota(nombre,edad, raza,idVeterinaria,especie,idPropietario);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void registrarPersonal(String nombre, String cedula, String turno){
        try{
            veterinaria.registrarPersonal(nombre,cedula,turno);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void registrarVeterinario(String nombre, String cedula, EspecialidadVeterinaria especialidad, String numeroLicencia){
        try{
            veterinaria.registrarVeterinario(nombre,cedula,especialidad,numeroLicencia);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void registrarPropietario(String nombre, String cedula, String telefono, String direccion){
        try{
            veterinaria.registrarPropietario(nombre,cedula,telefono,direccion);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }



    public LinkedList<Especie> especiesAElegir(){
        try{
            return veterinaria.especiesAElegir();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<EspecialidadVeterinaria> especialidadesAElegir(){
        try{
            return veterinaria.especialidadesAElegir();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
