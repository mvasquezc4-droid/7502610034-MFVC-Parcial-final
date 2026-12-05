package co.edu.udec.poo.maria.vasquez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Chofer {
    private int id;
    private String nombre;
    private String documento;
    private String telefono;
    private String licencia;
    private boolean disponible;
    private final List<Asignacion> asignaciones = new ArrayList<>();
    private final List<String> infracciones = new ArrayList<>();

    public Chofer(int id, String nombre, String documento, String telefono,
                  String licencia, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.licencia = licencia;
        this.disponible = disponible;
    }

    public boolean consultarDisponibilidad() {
        return disponible;
    }

    public void registrarInfraccion(String descripcion) {
        if (descripcion != null && !descripcion.isBlank()) {
            infracciones.add(descripcion);
        }
    }

    public void actualizarDatos(String telefono, String licencia) {
        this.telefono = telefono;
        this.licencia = licencia;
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
    public String getLicencia() { return licencia; }
    public boolean isDisponible() { return disponible; }
    public List<Asignacion> getAsignaciones() { return new ArrayList<>(asignaciones); }
    public List<String> getInfracciones() { return new ArrayList<>(infracciones); }

    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
