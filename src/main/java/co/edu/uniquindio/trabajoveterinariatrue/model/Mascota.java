package co.edu.uniquindio.trabajoveterinariatrue.model;

import java.util.LinkedList;

public class Mascota {
    private String nombre;
    private String raza;
    private String edad;
    private String idVeterinaria;
    private Especie especie;
    private Propietario propietario;
    private LinkedList<Consulta> consultas;


    public Mascota(String nombre, String edad, String raza, String idVeterinaria, Especie especie, Propietario propietario) {
        this.nombre=nombre;
        this.edad=edad;
        this.raza=raza;
        this.idVeterinaria=idVeterinaria;
        this.especie=especie;
        this.propietario=propietario;
        this.consultas = new LinkedList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getIdVeterinaria() {
        return idVeterinaria;
    }

    public void setIdVeterinaria(String idVeterinaria) {
        this.idVeterinaria = idVeterinaria;
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public LinkedList<Consulta> getConsultas(){
        return new LinkedList<>(consultas); // Retorna una copia para evitar modificación externa
    }

    public void agregarConsulta(Consulta consulta) {
        if (consulta == null) {
            throw new IllegalArgumentException("La consulta no puede ser nula");
        }
        consultas.add(consulta);
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "nombre='" + nombre + '\'' +
                ", raza='" + raza + '\'' +
                ", edad='" + edad + '\'' +
                ", idVeterinaria='" + idVeterinaria + '\'' +
                ", especie=" + especie +
                ", propietario=" + propietario +
                ", consultas=" + consultas.size() + " consultas" +
                '}';
    }
}
