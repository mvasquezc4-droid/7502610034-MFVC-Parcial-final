package co.edu.udec.poo.maria.vasquez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Colegio {
    private int id;
    private String nombre;
    private String direccion;
    private String tipo;
    private final List<Nino> ninos = new ArrayList<>();

    public Colegio(int id, String nombre, String direccion, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.tipo = tipo;
    }

    public void registrarColegio() {
        // El objeto queda registrado cuando se agrega al sistema desde la interfaz.
    }

    public void actualizarDatos(String nombre, String direccion, String tipo) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.tipo = tipo;
    }

    public List<Nino> consultarNinos() {
        return new ArrayList<>(ninos);
    }

    public void agregarNino(Nino nino) {
        if (nino != null && !ninos.contains(nino)) {
            ninos.add(nino);
            if (nino.getColegio() != this) {
                nino.asignarColegio(this);
            }
        }
    }

    public List<Nino> getNinos() { return ninos; }
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTipo() { return tipo; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
