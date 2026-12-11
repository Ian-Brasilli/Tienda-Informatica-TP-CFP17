package modelo;

/**
 * @author IAN-B
 * @version ZX
 * Modelo del Producto estándar con atributos, constructo, getters y setters
 */

public class Producto {
    private int id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;
    private boolean activo;

    public Producto() {
        this.activo = true;
    }

    public Producto(int id, String codigo, String nombre, String descripcion,
                    double precio, int stock, boolean activo) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.activo = activo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    // Se usa en el JComboBox de la venta para mostrar el producto de forma legible.
    @Override
    public String toString() {
        return codigo + " - " + nombre + " ($" + precio + ")";
    }
}