package co.edu.udec.poo.maria.vasquez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Minibus {
    private int id;
    private String placa;
    private int capacidad;
    private double kilometraje;
    private String estado;
    private final List<Asignacion> asignaciones = new ArrayList<>();

    public Minibus(int id, String placa, int capacidad, double kilometraje, String estado) {
        if (capacidad < 1 || capacidad > 10) {
            throw new IllegalArgumentException("La capacidad debe estar entre 1 y 10 niños.");
        }
        this.id = id;
        this.placa = placa;
        this.capacidad = capacidad;
        this.kilometraje = kilometraje;
        this.estado = estado;
    }

    public void registrarSalida() {
        if (!verificarDisponibilidad()) {
            throw new IllegalStateException("El minibús no está disponible.");
        }
        estado = "En servicio";
    }

    public void registrarRegreso() {
        estado = "Disponible";
    }

    public void actualizarKilometraje(double nuevoKilometraje) {
        if (nuevoKilometraje < kilometraje) {
            throw new IllegalArgumentException("El kilometraje no puede disminuir.");
        }
        kilometraje = nuevoKilometraje;
    }

    public boolean verificarDisponibilidad() {
        return "Disponible".equalsIgnoreCase(estado);
    }

    public void agregarAsignacion(Asignacion asignacion) {
        if (asignacion != null && !asignaciones.contains(asignacion)) {
            asignaciones.add(asignacion);
        }
    }

    public int getId() { return id; }
    public String getPlaca() { return placa; }
    public int getCapacidad() { return capacidad; }
    public double getKilometraje() { return kilometraje; }
    public String getEstado() { return estado; }
    public List<Asignacion> getAsignaciones() { return new ArrayList<>(asignaciones); }

    public void setPlaca(String placa) { this.placa = placa; }
    public void setEstado(String estado) { this.estado = estado; }
}
