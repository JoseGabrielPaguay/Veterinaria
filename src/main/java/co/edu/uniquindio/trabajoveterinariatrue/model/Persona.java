package co.edu.uniquindio.trabajoveterinariatrue.model;

public class Persona {
    private String nombre;
    private String cedula;



    public Persona(String nombre, String cedula) {
        this.nombre=nombre;
        this.cedula=cedula;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", cedula='" + cedula + '\'' +
                '}';
    }
}
