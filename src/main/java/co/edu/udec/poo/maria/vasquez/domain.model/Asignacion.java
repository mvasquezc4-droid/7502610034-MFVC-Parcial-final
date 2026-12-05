package co.edu.udec.poo.maria.vasquez.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Asignacion {
    private int id;
    private LocalDate fecha;
    private String jornada;
    private String estado;
    private Recorrido recorrido;
    private Minibus minibus;
    private Chofer chofer;
    private Asistente asistente;
    private final List<Viaje> viajes = new ArrayList<>();

    public Asignacion(int id, LocalDate fecha, String jornada, String estado) {
        this.id = id;
        this.fecha = fecha;
        this.jornada = jornada;
        this.estado = estado;
    }

    public void asignarMinibus(Minibus minibus) {
        if (minibus == null || !minibus.verificarDisponibilidad()) {
            throw new IllegalArgumentException("El minibús no está disponible.");
        }
        this.minibus = minibus;
        minibus.agregarAsignacion(this);
    }

    public void asignarChofer(Chofer chofer) {
        if (chofer == null || !chofer.consultarDisponibilidad()) {
            throw new IllegalArgumentException("El chofer no está disponible.");
        }
        this.chofer = chofer;
        chofer.agregarAsignacion(this);
    }

    public void asignarAsistente(Asistente asistente) {
        if (asistente == null || !asistente.consultarDisponibilidad()) {
            throw new IllegalArgumentException("El asistente no está disponible.");
        }
        this.asistente = asistente;
        asistente.agregarAsignacion(this);
    }

    public boolean verificarDisponibilidad() {
        return minibus != null && minibus.verificarDisponibilidad()
                && chofer != null && chofer.consultarDisponibilidad()
                && asistente != null && asistente.consultarDisponibilidad();
    }

    public void setRecorrido(Recorrido recorrido) {
        this.recorrido = recorrido;
        if (recorrido != null) recorrido.agregarAsignacion(this);
    }

    public void agregarViaje(Viaje viaje) {
        if (viaje != null && !viajes.contains(viaje)) {
            viajes.add(viaje);
        }
    }

    public int getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public String getJornada() { return jornada; }
    public String getEstado() { return estado; }
    public Recorrido getRecorrido() { return recorrido; }
    public Minibus getMinibus() { return minibus; }
    public Chofer getChofer() { return chofer; }
    public Asistente getAsistente() { return asistente; }
    public List<Viaje> getViajes() { return new ArrayList<>(viajes); }

    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public void setJornada(String jornada) { this.jornada = jornada; }
    public void setEstado(String estado) { this.estado = estado; }
}
