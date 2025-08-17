package co.edu.uniquindio.trabajoveterinariatrue.model;

public class Personal extends Persona{
    private String turno;


    public Personal(String nombre, String cedula, String turno) {
        super(nombre, cedula);
        this.turno=turno;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return "Personal{" +
                "nombre='" + getNombre() + '\'' +
                ", cedula='" + getCedula() + '\'' +
                ", turno='" + turno + '\'' +
                '}';
    }
}
