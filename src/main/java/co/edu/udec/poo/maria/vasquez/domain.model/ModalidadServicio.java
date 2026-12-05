package co.edu.udec.poo.maria.vasquez.domain.model;

import java.util.Arrays;
import java.util.List;

public class ModalidadServicio {
    private int id;
    private String nombre;
    private String descripcion;

    public ModalidadServicio(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String consultarModalidad() {
        return nombre;
    }

    public String obtenerJornadas() {
        return descripcion;
    }

    public List<String> listarJornadasDisponibles() {
        return Arrays.asList("Solo mañana", "Solo mediodía", "Solo tarde",
                "Mañana-mediodía", "Mañana-tarde", "Mediodía-tarde");
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
