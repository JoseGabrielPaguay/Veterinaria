package co.edu.uniquindio.trabajoveterinariatrue.model;

import java.util.LinkedList;

public class Historial {

    private LinkedList<Consulta> consultas;
    private String idVeterinaria;
    private Mascota mascota;


    public Historial(Mascota mascota, String idVeterinaria) {
        if (mascota == null) {
            throw new IllegalArgumentException("La mascota no puede ser nula");
        }
        if (idVeterinaria == null || idVeterinaria.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de veterinaria no puede ser nulo o vacío");
        }
        this.mascota = mascota;
        this.idVeterinaria = idVeterinaria.trim();
        this.consultas = new LinkedList<>();
    }

    public void agregarConsulta(Consulta consulta) {
        if (consulta == null) {
            throw new IllegalArgumentException("La consulta no puede ser nula");
        }
        consultas.add(consulta);
    }

    public LinkedList<Consulta> obtenerConsultasMascotaId(String idMascota) {
        if (idMascota == null || idMascota.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de mascota no puede ser nulo o vacío");
        }

        LinkedList<Consulta> consultasMascota = new LinkedList<>();
        for (Consulta consulta : consultas) {
            if (consulta.getMascota().getIdVeterinaria().equals(idMascota.trim())) {
                consultasMascota.add(consulta);
            }
        }
        return consultasMascota;
    }

    public LinkedList<Consulta> getConsultas() {
        return consultas;
    }

    public void setConsultas(LinkedList<Consulta> consultas) {
        this.consultas = consultas;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public String getIdVeterinaria() {
        return idVeterinaria;
    }

    public void setIdVeterinaria(String idVeterinaria) {
        this.idVeterinaria = idVeterinaria;
    }

    @Override
    public String toString() {
        return "Historial{" +
                "mascota=" + mascota +
                ", idVeterinaria='" + idVeterinaria + '\'' +
                ", consultas=" + consultas.size() + " consultas" +
                '}';
    }
}
