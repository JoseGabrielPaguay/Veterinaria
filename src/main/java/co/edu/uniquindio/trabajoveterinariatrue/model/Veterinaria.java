package co.edu.uniquindio.trabajoveterinariatrue.model;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.LinkedList;

public class Veterinaria {

    private String nombre;
    private LinkedList<Propietario> propietarios = new LinkedList<>();
    private LinkedList<Mascota> mascotas = new LinkedList<>();
    private LinkedList<Veterinario> veterinarios = new LinkedList<>();
    private LinkedList<Cita> citas = new LinkedList<>();
    private LinkedList<Personal> personales = new LinkedList<>();
    private LinkedList<Consulta> consultas = new LinkedList<>();
    private LinkedList<Historial> historiales = new LinkedList<>();



    public Veterinaria(String nombre) {
        this.nombre=nombre;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void registrarPropietario(Propietario propietario) {
        if (propietario == null) {
            throw new IllegalArgumentException("El propietario no puede ser nulo");
        }
        propietarios.add(propietario);
    }

    public void registrarMascota(String nombre, String edad, String raza, String idVeterinaria, Especie especie, String idPropietario) throws Exception {
        if (nombre == null || nombre.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (edad == null || edad.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (raza == null || raza.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (idVeterinaria == null || idVeterinaria.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (especie == null ) {
            throw new Exception("Falta completar");
        }
        Propietario propietario= buscarPropietarioCedula(idPropietario);
        Mascota mascota = new Mascota(nombre,edad, raza,idVeterinaria,especie,propietario);
        mascotas.add(mascota);

    }

    public void registrarPropietario(String nombre, String cedula, String telefono, String direccion) throws Exception {
        if (nombre == null || nombre.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (cedula == null || cedula.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (telefono == null || telefono.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (direccion == null || direccion.isBlank()) {
            throw new Exception("Falta completar");
        }

        Propietario propietario = new Propietario(nombre,cedula,telefono,direccion);
        propietarios.add(propietario);

    }
    public void registrarVeterinario(String nombre, String cedula, EspecialidadVeterinaria especialidad, String numeroLicencia) throws Exception {
        if (nombre == null || nombre.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (cedula == null || cedula.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (especialidad == null) {
            throw new Exception("Falta completar");
        }
        if (numeroLicencia == null || numeroLicencia.isBlank()) {
            throw new Exception("Falta completar");
        }

        Veterinario veterinario = new Veterinario(nombre,cedula,especialidad,numeroLicencia);
        veterinarios.add(veterinario);

    }
    public void registrarPersonal(String nombre, String cedula, String turno) throws Exception {
        if (nombre == null || nombre.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (cedula == null || cedula.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (turno== null || turno.isBlank()) {
            throw new Exception("Falta completar");
        }

        Personal personal = new Personal(nombre,cedula,turno);
        personales.add(personal);

    }

    public void registrarConsulta(String fecha, String hora, String idMascota, Veterinario veterinario, String motivo, String diagnostico) throws Exception {
        if (fecha == null || fecha.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (hora == null || hora.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (idMascota== null  ) {
            throw new Exception("Falta completar");
        }
        if (veterinario== null ) {
            throw new Exception("Falta completar");
        }
        if (motivo== null  || motivo.isBlank()) {
            throw new Exception("Falta completar");
        }
        if (diagnostico== null  || diagnostico.isBlank()) {
            throw new Exception("Falta completar");
        }
        Mascota mascota = buscarMascotaId(idMascota);
        Consulta consulta = new Consulta(fecha,hora,mascota,veterinario,motivo,diagnostico);
        consultas.add(consulta);
    }



    public Propietario buscarPropietarioCedula(String cedula) throws Exception {
        if (cedula == null || cedula.isBlank()) {
            throw new Exception("La cédula del propietario es obligatoria.");
        }
        for (Propietario propietario : propietarios) {
            if (propietario.getCedula().equals(cedula)) {

                return propietario;
            }
        }
        throw new Exception("No se encontró un propietario con la cédula: " + cedula);
    }

    public LinkedList<Especie> especiesAElegir(){
        return new LinkedList<>(Arrays.asList(Especie.values()));
    }

    public LinkedList<EspecialidadVeterinaria> especialidadesAElegir(){
        return new LinkedList<>(Arrays.asList(EspecialidadVeterinaria.values()));
    }

    public LinkedList<Consulta> consultasPorDia(String dia) {
        LinkedList<Consulta> consultasDia = new LinkedList<>();
        for (Consulta consulta : consultas) {
            if (consulta.getFecha().equalsIgnoreCase(dia)) {
                consultasDia.add(consulta);
            }
        }
        return consultasDia;
    }




    public Historial buscarHistorialPorMascota(String idVeterinaria) {
        Mascota mascota = buscarMascotaId(idVeterinaria);

        for (Historial h : historiales) {
            if (h.getMascota().equals(mascota)) {
                return h;
            }
        }
        return null;
    }



    public LinkedList<Mascota> buscarMascotasPorPropietario(String cedula) throws Exception {
        Propietario propietario= buscarPropietarioCedula(cedula);

        LinkedList<Mascota> resultado = new LinkedList<>();
        for (Mascota m : mascotas) {
            if (m.getPropietario().equals(propietario)) {
                resultado.add(m);
            }
        }
        return resultado;
    }


    public Mascota buscarMascotaId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede ser nulo o vacío");
        }

        for (Mascota mascota : mascotas) {
            if (mascota.getIdVeterinaria().equals(id.trim())) {
                return mascota;
            }
        }
        return null;
    }



    public LinkedList<Propietario> getPropietarios() {
        return new LinkedList<>(propietarios);
    }

    public LinkedList<Mascota> getMascotas() {
        return new LinkedList<>(mascotas);
    }

    public LinkedList<Veterinario> getVeterinarios() {
        return new LinkedList<>(veterinarios);
    }

    public LinkedList<Cita> getCitas() {
        return new LinkedList<>(citas);
    }

    public LinkedList<Personal> getPersonal() {
        return new LinkedList<>(personales);
    }

    public LinkedList<Consulta> getConsultas() {
        return new LinkedList<>(consultas);
    }

    public LinkedList<Historial> getHistoriales() {
        return new LinkedList<>(historiales);
    }

    @Override
    public String toString() {
        return "Veterinaria{" +
                "nombre='" + nombre + '\'' +
                ", propietarios=" + propietarios.size() + " propietarios" +
                ", mascotas=" + mascotas.size() + " mascotas" +
                ", veterinarios=" + veterinarios.size() + " veterinarios" +
                ", citas=" + citas.size() + " citas" +
                ", personal=" + personales.size() + " personal" +
                ", consultas=" + consultas.size() + " consultas" +
                ", historiales=" + historiales.size() + " historiales" +
                '}';
    }
}
