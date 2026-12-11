package modelo;

/**
 * @author IAN-B
 * @version ZX
 * Clase de usuario básica con constructos, getters y setters
 */

public class Usuario {
    private int id;
    private String nombreUsuario;
    private String clave;
    private String rol;
    private boolean activo;
    private String fechaRegistro;
    private String apellido; 
    private String documento;

    public Usuario() {
        this.activo = true;
    }

    public Usuario(String nombreUsuario, String clave, String rol) {
        this.nombreUsuario = nombreUsuario;
        this.clave = clave;
        this.rol = rol;
        this.activo = true;
    }

    public Usuario(String nombreUsuario, String clave, String rol, String apellido, String documento) {
        this.nombreUsuario = nombreUsuario;
        this.clave = clave;
        this.rol = rol;
        this.apellido = apellido;
        this.documento = documento;
        this.activo = true;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    
    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }
    
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
}