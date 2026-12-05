package co.edu.udec.poo.maria.vasquez.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Apoderado {
    private int id;
    private String nombre;
    private String documento;
    private String telefono;
    private String correo;
    private String direccion;
    private final List<Contrato> contratos = new ArrayList<>();

    public Apoderado(int id, String nombre, String documento, String telefono,
                     String correo, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public void registrarContrato(Contrato contrato) {
        if (contrato != null && !contratos.contains(contrato)) {
            contratos.add(contrato);
            if (contrato.getApoderado() != this) {
                contrato.setApoderado(this);
            }
        }
    }

    public void actualizarDatos(String telefono, String correo, String direccion) {
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public List<Contrato> consultarContratos() {
        return new ArrayList<>(contratos);
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDocumento(String documento) { this.documento = documento; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
