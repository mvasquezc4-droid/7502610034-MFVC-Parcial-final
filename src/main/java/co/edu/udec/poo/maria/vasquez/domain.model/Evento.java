package co.edu.udec.poo.maria.vasquez.domain.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Evento {
    private int id;
    private String tipo;
    private String descripcion;
    private LocalDate fecha;
    private LocalTime hora;
    private String observaciones;
    private Viaje viaje;

    public Evento(int id, String tipo, String descripcion, LocalDate fecha,
                  LocalTime hora, String observaciones) {
        this.id = id;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.hora = hora;
        this.observaciones = observaciones;
    }

    public void registrarEvento() {
        if (tipo == null || tipo.isBlank() || descripcion == null || descripcion.isBlank()) {
            throw new IllegalStateException("El tipo y la descripción del evento son obligatorios.");
        }
    }

    public void actualizarEvento(String tipo, String descripcion, String observaciones) {
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.observaciones = observaciones;
    }

    public String consultarEvento() {
        return tipo + ": " + descripcion;
    }

    public void setViaje(Viaje viaje) { this.viaje = viaje; }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHora() { return hora; }
    public String getObservaciones() { return observaciones; }
    public Viaje getViaje() { return viaje; }

    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
