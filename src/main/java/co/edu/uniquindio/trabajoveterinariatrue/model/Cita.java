package co.edu.uniquindio.trabajoveterinariatrue.model;

public class Cita {
    private String fecha;
    private String hora;
    private Veterinario veterinario;
    private String lugar;


    public Cita(String fecha, String lugar, Veterinario veterinario, String hora) {
        this.fecha = fecha;
        this.lugar = lugar;
        this.veterinario = veterinario;
        this.hora = hora;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    @Override
    public String toString() {
        return "Cita{" +
                "fecha='" + fecha + '\'' +
                ", hora='" + hora + '\'' +
                ", veterinario=" + veterinario +
                ", lugar='" + lugar + '\'' +
                '}';
    }
}
