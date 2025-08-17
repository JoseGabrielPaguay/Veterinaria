package co.edu.uniquindio.trabajoveterinariatrue.controller;

import co.edu.uniquindio.trabajoveterinariatrue.model.Consulta;
import co.edu.uniquindio.trabajoveterinariatrue.model.Veterinaria;

import java.util.LinkedList;

public class CitasDiaController {
    Veterinaria veterinaria;

    public void setVeterinaria(Veterinaria veterinaria){
        this.veterinaria = veterinaria;
    }

    public LinkedList<Consulta> obtenerCitasDia(String dia) throws Exception {
        return veterinaria.consultasPorDia(dia);
    }
}
