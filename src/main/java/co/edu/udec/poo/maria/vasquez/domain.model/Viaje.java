package co.edu.udec.poo.maria.vasquez.domain.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Viaje {
    private int id;
    private LocalDate fecha;
    private LocalTime horaSalida;
    private LocalTime horaLlegadaColegio;
    private LocalTime horaRegresoCochera;
    private double kilometrajeInicial;
    private double kilometrajeFinal;
    private Asignacion asignacion;
    private final List<Evento> eventos = new ArrayList<>();
    private boolean iniciado;
    private boolean finalizado;

    public Viaje(int id, LocalDate fecha, LocalTime horaSalida,
                 LocalTime horaLlegadaColegio, LocalTime horaRegresoCochera,
                 double kilometrajeInicial, double kilometrajeFinal) {
        this.id = id;
        this.fecha = fecha;
        this.horaSalida = horaSalida;
        this.horaLlegadaColegio = horaLlegadaColegio;
        this.horaRegresoCochera = horaRegresoCochera;
        this.kilometrajeInicial = kilometrajeInicial;
        this.kilometrajeFinal = kilometrajeFinal;
    }

    public void iniciarViaje() {
        if (finalizado) throw new IllegalStateException("El viaje ya fue finalizado.");
        iniciado = true;
    }

    public void finalizarViaje() {
        if (!iniciado) throw new IllegalStateException("Primero debe iniciar el viaje.");
        if (kilometrajeFinal < kilometrajeInicial) {
            throw new IllegalStateException("El kilometraje final no puede ser menor al inicial.");
        }
        finalizado = true;
        if (asignacion != null && asignacion.getMinibus() != null) {
            asignacion.getMinibus().actualizarKilometraje(kilometrajeFinal);
            asignacion.getMinibus().registrarRegreso();
        }
    }

    public double calcularKilometros() {
        return Math.max(0, kilometrajeFinal - kilometrajeInicial);
    }

    public void registrarEvento(Evento evento) {
        if (evento != null && !eventos.contains(evento)) {
            eventos.add(evento);
            evento.setViaje(this);
        }
    }

    public void setAsignacion(Asignacion asignacion) {
        this.asignacion = asignacion;
        if (asignacion != null) asignacion.agregarViaje(this);
    }

    public int getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHoraSalida() { return horaSalida; }
    public LocalTime getHoraLlegadaColegio() { return horaLlegadaColegio; }
    public LocalTime getHoraRegresoCochera() { return horaRegresoCochera; }
    public double getKilometrajeInicial() { return kilometrajeInicial; }
    public double getKilometrajeFinal() { return kilometrajeFinal; }
    public Asignacion getAsignacion() { return asignacion; }
    public List<Evento> getEventos() { return new ArrayList<>(eventos); }
    public boolean isIniciado() { return iniciado; }
    public boolean isFinalizado() { return finalizado; }

    public void setHoraSalida(LocalTime horaSalida) { this.horaSalida = horaSalida; }
    public void setHoraLlegadaColegio(LocalTime horaLlegadaColegio) { this.horaLlegadaColegio = horaLlegadaColegio; }
    public void setHoraRegresoCochera(LocalTime horaRegresoCochera) { this.horaRegresoCochera = horaRegresoCochera; }
    public void setKilometrajeFinal(double kilometrajeFinal) { this.kilometrajeFinal = kilometrajeFinal; }
}
