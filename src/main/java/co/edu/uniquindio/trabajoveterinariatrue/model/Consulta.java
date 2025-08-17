package co.edu.uniquindio.trabajoveterinariatrue.model;

public class Consulta {
    private String fecha;
    private String hora;
    private Mascota mascota;
    private Veterinario veterinario;
    private String motivo;
    private String diagnostico;

    public Consulta(String fecha, String hora, Mascota mascota, Veterinario veterinario, String motivo, String diagnostico) {
        this.fecha = fecha;
        this.hora = hora;
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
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

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }


    @Override
    public String toString() {
        return "Consulta{" +
                "fecha='" + fecha + '\'' +
                ", hora='" + hora + '\'' +
                ", mascota=" + mascota +
                ", veterinario=" + veterinario +
                ", motivo='" + motivo + '\'' +
                ", diagnostico='" + diagnostico + '\''
                ;
    }
}
