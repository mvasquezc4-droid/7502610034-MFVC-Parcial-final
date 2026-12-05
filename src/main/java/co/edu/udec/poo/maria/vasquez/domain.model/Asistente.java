package co.edu.udec.poo.maria.vasquez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Asistente {
    private int id;
    private String nombre;
    private String documento;
    private String telefono;
    private boolean disponible;
    private final List<Asignacion> asignaciones = new ArrayList<>();
    private final List<String> evaluacionesDesempeno = new ArrayList<>();

    public Asistente(int id, String nombre, String documento, String telefono,
                     boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.disponible = disponible;
    }

    public boolean consultarDisponibilidad() {
        return disponible;
    }

    public void registrarDesempeno(String evaluacion) {
        if (evaluacion != null && !evaluacion.isBlank()) {
            evaluacionesDesempeno.add(evaluacion);
        }
    }

    public void actualizarDatos(String telefono) {
        this.telefono = telefono;
    }

    public void agregarAsignacion(Asignacion asignacion) {
        if (asignacion != null && !asignaciones.contains(asignacion)) {
            asignaciones.add(asignacion);
        }
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public String getTelefono() { return telefono; }
    public boolean isDisponible() { return disponible; }
    public List<Asignacion> getAsignaciones() { return new ArrayList<>(asignaciones); }
    public List<String> getEvaluacionesDesempeno() { return new ArrayList<>(evaluacionesDesempeno); }

    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
