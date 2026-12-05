package co.edu.udec.poo.maria.vasquez.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Contrato {
    private int id;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estado;
    private double valorMensual;
    private Apoderado apoderado;
    private Tarifa tarifa;
    private ModalidadServicio modalidadServicio;
    private final List<Nino> ninos = new ArrayList<>();
    private final List<Recorrido> recorridos = new ArrayList<>();

    public Contrato(int id, LocalDate fechaInicio, LocalDate fechaFin,
                    String estado, double valorMensual) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.valorMensual = valorMensual;
    }

    public void crearContrato() {
        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new IllegalStateException("Las fechas del contrato no son válidas.");
        }
        estado = "Activo";
    }

    public void renovarContrato(LocalDate nuevaFechaFin) {
        if (nuevaFechaFin == null || (fechaFin != null && nuevaFechaFin.isBefore(fechaFin))) {
            throw new IllegalArgumentException("La nueva fecha debe ser posterior a la fecha final actual.");
        }
        fechaFin = nuevaFechaFin;
        estado = "Activo";
    }

    public void cancelarContrato() {
        estado = "Cancelado";
    }

    public double calcularValor() {
        valorMensual = tarifa != null ? tarifa.calcularPrecio() : valorMensual;
        return valorMensual;
    }

    public boolean verificarVigencia() {
        LocalDate hoy = LocalDate.now();
        return "Activo".equalsIgnoreCase(estado)
                && fechaInicio != null && fechaFin != null
                && !hoy.isBefore(fechaInicio) && !hoy.isAfter(fechaFin);
    }

    public void setApoderado(Apoderado apoderado) {
        this.apoderado = apoderado;
        if (apoderado != null && !apoderado.consultarContratos().contains(this)) {
            apoderado.registrarContrato(this);
        }
    }

    public void agregarNino(Nino nino) {
        if (nino != null && !ninos.contains(nino)) {
            ninos.add(nino);
            nino.agregarContrato(this);
        }
    }

    public void agregarRecorrido(Recorrido recorrido) {
        if (recorrido != null && !recorridos.contains(recorrido)) {
            recorridos.add(recorrido);
        }
    }

    public void setTarifa(Tarifa tarifa) { this.tarifa = tarifa; }
    public void setModalidadServicio(ModalidadServicio modalidadServicio) {
        this.modalidadServicio = modalidadServicio;
    }

    public int getId() { return id; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public String getEstado() { return estado; }
    public double getValorMensual() { return valorMensual; }
    public Apoderado getApoderado() { return apoderado; }
    public Tarifa getTarifa() { return tarifa; }
    public ModalidadServicio getModalidadServicio() { return modalidadServicio; }
    public List<Nino> getNinos() { return new ArrayList<>(ninos); }
    public List<Recorrido> getRecorridos() { return new ArrayList<>(recorridos); }

    public void setEstado(String estado) { this.estado = estado; }
    public void setValorMensual(double valorMensual) { this.valorMensual = valorMensual; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
}
