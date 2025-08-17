package co.edu.uniquindio.trabajoveterinariatrue.model;

import java.util.LinkedList;

public class Propietario extends Persona {
    private String telefono;
    private String direccion;
    public LinkedList<Mascota> mascotas;


    public Propietario(String nombre, String cedula, String telefono, String direccion) {
        super(nombre, cedula);
        this.telefono=telefono;
        this.direccion=direccion;
        this.mascotas= new LinkedList<>();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Propietario{" +
                "nombre='" + getNombre() + '\'' +
                ", cedula='" + getCedula() + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}
