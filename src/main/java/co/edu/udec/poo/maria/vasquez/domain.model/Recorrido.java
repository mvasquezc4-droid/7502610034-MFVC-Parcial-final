package co.edu.udec.poo.maria.vasquez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Recorrido {
    private int id;
    private String nombre;
    private String barrio;
    private String jornada;
    private double distanciaKm;
    private int cuposDisponibles;
    private final List<Nino> ninos = new ArrayList<>();
    private final List<Asignacion> asignaciones = new ArrayList<>();

    public Recorrido(int id, String nombre, String barrio, String jornada,
                     double distanciaKm, int cuposDisponibles) {
        this.id = id;
        this.nombre = nombre;
        this.barrio = barrio;
        this.jornada = jornada;
        this.distanciaKm = distanciaKm;
        this.cuposDisponibles = cuposDisponibles;
    }

    public void agregarNino(Nino nino) {
        if (nino == null || ninos.contains(nino)) return;
        if (cuposDisponibles <= 0) {
            throw new IllegalStateException("No hay cupos disponibles en este recorrido.");
        }
        ninos.add(nino);
        cuposDisponibles--;
        nino.agregarRecorrido(this);
    }

    public void eliminarNino(Nino nino) {
        if (ninos.remove(nino)) {
            cuposDisponibles++;
        }
    }

    public int consultarCupos() {
        return cuposDisponibles;
    }

    public double calcularDistancia() {
        return distanciaKm;
    }

    public void agregarAsignacion(Asignacion asignacion) {
        if (asignacion != null && !asignaciones.contains(asignacion)) {
            asignaciones.add(asignacion);
        }
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getBarrio() { return barrio; }
    public String getJornada() { return jornada; }
    public double getDistanciaKm() { return distanciaKm; }
    public int getCuposDisponibles() { return cuposDisponibles; }
    public List<Nino> getNinos() { return new ArrayList<>(ninos); }
    public List<Asignacion> getAsignaciones() { return new ArrayList<>(asignaciones); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setBarrio(String barrio) { this.barrio = barrio; }
    public void setJornada(String jornada) { this.jornada = jornada; }
    public void setDistanciaKm(double distanciaKm) { this.distanciaKm = distanciaKm; }
    public void setCuposDisponibles(int cuposDisponibles) {
        if (cuposDisponibles < 0) throw new IllegalArgumentException("Los cupos no pueden ser negativos.");
        this.cuposDisponibles = cuposDisponibles;
    }
}
