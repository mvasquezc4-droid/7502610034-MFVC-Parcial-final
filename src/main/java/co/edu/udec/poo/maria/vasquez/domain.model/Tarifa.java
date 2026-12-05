package co.edu.udec.poo.maria.vasquez.domain.model;

public class Tarifa {
    private int id;
    private double valorBase;
    private double descuento;
    private String criterioDescuento;

    public Tarifa(int id, double valorBase, double descuento, String criterioDescuento) {
        this.id = id;
        this.valorBase = valorBase;
        this.descuento = descuento;
        this.criterioDescuento = criterioDescuento;
    }

    public double calcularPrecio() {
        return valorBase - aplicarDescuento();
    }

    public double aplicarDescuento() {
        double porcentaje = Math.max(0, Math.min(descuento, 100));
        return valorBase * porcentaje / 100.0;
    }

    public void actualizarTarifa(double valorBase, double descuento, String criterioDescuento) {
        if (valorBase < 0 || descuento < 0 || descuento > 100) {
            throw new IllegalArgumentException("Verifica el valor base y el descuento.");
        }
        this.valorBase = valorBase;
        this.descuento = descuento;
        this.criterioDescuento = criterioDescuento;
    }

    public int getId() { return id; }
    public double getValorBase() { return valorBase; }
    public double getDescuento() { return descuento; }
    public String getCriterioDescuento() { return criterioDescuento; }

    public void setValorBase(double valorBase) { this.valorBase = valorBase; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    public void setCriterioDescuento(String criterioDescuento) { this.criterioDescuento = criterioDescuento; }
}
