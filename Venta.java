package modelo;

/**
 * @author IAN-B
 * @version ZX
 * Modelo de ventas estándar con atributos, constructo, getters y setters
 */

import java.util.ArrayList;

public class Venta {
    private int id;
    private String fecha;          
    private int clienteId;
    private double total;
    private ArrayList<DetalleVenta> detalles;

    public Venta() {
        this.detalles = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public ArrayList<DetalleVenta> getDetalles() { return detalles; }

    public void agregarDetalle(DetalleVenta d) {
        detalles.add(d);
        total = total + d.getSubtotal();
    }
}