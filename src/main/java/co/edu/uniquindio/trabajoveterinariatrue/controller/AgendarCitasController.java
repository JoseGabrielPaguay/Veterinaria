package co.edu.uniquindio.trabajoveterinariatrue.controller;

import co.edu.uniquindio.trabajoveterinariatrue.model.*;

import java.util.LinkedList;

public class AgendarCitasController {
    Veterinaria veterinaria;
    public void setVeterinaria(Veterinaria veterinaria){
        this.veterinaria = veterinaria;
    }

    public void registrarConsulta(String fecha, String hora, String idMascota, Veterinario veterinario, String motivo, String diagnostico){
        try{
            veterinaria.registrarConsulta(fecha,hora,idMascota,veterinario,motivo,diagnostico);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<Veterinario> obtenerVeterinarios(){
        try{
            return veterinaria.getVeterinarios();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
