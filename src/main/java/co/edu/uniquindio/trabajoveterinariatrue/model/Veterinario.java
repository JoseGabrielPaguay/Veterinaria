package co.edu.uniquindio.trabajoveterinariatrue.model;

public class Veterinario extends Persona{
    private EspecialidadVeterinaria especialidad;
    private String numeroLicencia;


    public Veterinario(String nombre, String cedula, EspecialidadVeterinaria especialidad, String numeroLicencia) {
        super(nombre, cedula);
        this.especialidad = especialidad;
        this.numeroLicencia = numeroLicencia;
    }

    public EspecialidadVeterinaria getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(EspecialidadVeterinaria especialidad) {
        this.especialidad = especialidad;
    }

    public String getNumeroLicencia() {
        return numeroLicencia;
    }

    public void setNumeroLicencia(String numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }

    @Override
    public String toString() {
        return "Veterinario: " +
                "nombre: " + getNombre() + '\'' +
                ", cedula: " + getCedula() + '\'' +
                ", especialidad: " + especialidad +
                ", numeroLicencia: " + numeroLicencia + '\''
                ;
    }
}
