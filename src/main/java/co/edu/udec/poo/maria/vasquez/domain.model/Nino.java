package co.edu.udec.poo.maria.vasquez.domain.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Nino {
    private int id;
    private String nombre;
    private int edad;
    private String direccion;
    private LocalTime horaRecogida;
    private LocalTime horaRegreso;
    private Colegio colegio;
    private final List<Contrato> contratos = new ArrayList<>();
    private final List<Recorrido> recorridos = new ArrayList<>();

    public Nino(int id, String nombre, int edad, String direccion,
                LocalTime horaRecogida, LocalTime horaRegreso) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.direccion = direccion;
        this.horaRecogida = horaRecogida;
        this.horaRegreso = horaRegreso;
    }

    public void actualizarDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Recorrido consultarRecorrido() {
        return recorridos.isEmpty() ? null : recorridos.get(0);
    }

    public void asignarColegio(Colegio colegio) {
        if (this.colegio != null) {
            this.colegio.getNinos().remove(this);
        }
        this.colegio = colegio;
        if (colegio != null && !colegio.getNinos().contains(this)) {
            colegio.agregarNino(this);
        }
    }

    public void agregarContrato(Contrato contrato) {
        if (contrato != null && !contratos.contains(contrato)) {
            contratos.add(contrato);
        }
    }

    public void agregarRecorrido(Recorrido recorrido) {
        if (recorrido != null && !recorridos.contains(recorrido)) {
            recorridos.add(recorrido);
        }
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getDireccion() { return direccion; }
    public LocalTime getHoraRecogida() { return horaRecogida; }
    public LocalTime getHoraRegreso() { return horaRegreso; }
    public Colegio getColegio() { return colegio; }
    public List<Contrato> getContratos() { return new ArrayList<>(contratos); }
    public List<Recorrido> getRecorridos() { return new ArrayList<>(recorridos); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setHoraRecogida(LocalTime horaRecogida) { this.horaRecogida = horaRecogida; }
    public void setHoraRegreso(LocalTime horaRegreso) { this.horaRegreso = horaRegreso; }
}
