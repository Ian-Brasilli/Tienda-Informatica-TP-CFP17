package controlador;

/**
 * @author IAN-B
 * @version ZX
 * Clase encargada de los controles y funciones de la información que circula
 */

import datos.DAO;
import modelo.Cliente;
import modelo.DetalleVenta;
import modelo.Producto;
import modelo.Usuario;
import modelo.Venta;

import java.sql.SQLException;
import java.util.ArrayList;

public class Controlador {
    private int ultimaVentaId;
    private final DAO dao = new DAO();
    public static Usuario usuarioLogueado = null; 

    public String validarLogin(String usuario, String clave) {
        if (usuario == null || usuario.trim().isEmpty() || clave == null || clave.trim().isEmpty())
            return "Debe completar usuario y contraseña.";
            
        try {
            Usuario u = dao.validarUsuario(usuario, clave);
            if (u != null) {
                usuarioLogueado = u; 
                dao.registrarMovimiento(u.getNombreUsuario(), "Inició sesión en el sistema");
                return ""; 
            } else {
                return "Usuario o contraseña incorrectos o cuenta inactiva.";
            }
        } catch (SQLException e) {
            return "Error al conectar con la base de datos.";
        }
    }

    public String registrarUsuario(String usuario, String clave, String repetirClave, String apellido, String documento) {
        if (usuarioLogueado == null || !usuarioLogueado.getRol().equals("admin")) {
            return "Solo un administrador puede crear nuevos usuarios.";
        }
        
        if (usuario.isEmpty() || clave.isEmpty() || apellido.isEmpty() || documento.isEmpty())
            return "Todos los campos son obligatorios.";

        if (usuario.length() < 3 || usuario.length() > 20) 
            return "El nombre de usuario debe tener entre 3 y 20 caracteres.";
        if (clave.length() < 4) 
            return "La contraseña debe tener al menos 4 caracteres.";
        if (!clave.equals(repetirClave))
            return "Las contraseñas no coinciden.";
            
        if (!esSoloLetras(apellido)) 
            return "El apellido no puede contener números ni caracteres especiales.";
        if (apellido.length() < 2 || apellido.length() > 20) 
            return "El apellido debe tener entre 2 y 20 caracteres.";
            
        if (!esSoloNumeros(documento)) 
            return "El documento debe contener solo números.";
        if (documento.length() < 7 || documento.length() > 9) 
            return "El documento debe tener entre 7 y 9 números.";

        try {
            if (dao.existeUsuario(usuario))
                return "El nombre de usuario ya está en uso.";
                
            Usuario nuevo = new Usuario(usuario, clave, "vendedor");
            
            dao.insertarUsuario(nuevo);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), "Registró al usuario: " + usuario);
            return "";
        } catch (SQLException e) {
            return "No se pudo registrar el usuario.";
        }
    }

    public ArrayList<Cliente> listarClientes(String filtro) {
        try { return dao.listarClientes(filtro); } 
        catch (SQLException e) { return new ArrayList<>(); }
    }

    public String guardarCliente(String nombre, String apellido, String documento, String telefono, String email, String domicilio) {
        if (nombre.isEmpty() || apellido.isEmpty() || documento.isEmpty() || telefono.isEmpty() || email.isEmpty() || domicilio.isEmpty())
            return "Todos los campos son obligatorios.";
        
        if (!esSoloLetras(nombre)) return "El nombre no puede contener números ni caracteres especiales.";
        if (nombre.length() < 3 || nombre.length() > 20) return "El nombre debe tener entre 3 y 20 caracteres.";
        
        if (!esSoloLetras(apellido)) return "El apellido no puede contener números ni caracteres especiales.";
        if (apellido.length() < 2 || apellido.length() > 20) return "El apellido debe tener entre 2 y 20 caracteres.";
        
        if (!esSoloNumeros(documento)) return "El documento debe contener solo números.";
        if (!esTelefonoValido(telefono)) return "El teléfono contiene caracteres inválidos.";
        if (!emailContieneArroba(email)) return "El email no tiene un formato válido.";

        if (documento.length() < 7 || documento.length() > 8) 
            return "El documento debe tener entre 7 y 8 números.";
        if (telefono.length() < 8 || telefono.length() > 15) 
            return "El teléfono debe tener entre 8 y 15 caracteres.";

        try {
            if (dao.existeDocumento(documento.trim(), -1)) return "Documento ya registrado.";
            Cliente c = new Cliente();
            c.setNombre(nombre); c.setApellido(apellido); c.setDocumento(documento);
            c.setTelefono(telefono); c.setEmail(email); c.setDomicilio(domicilio);
            dao.insertarCliente(c);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), "Alta cliente: " + nombre + " " + apellido);
            return "";
        } catch (SQLException e) { return "Error de conexión."; }
    }

    public String modificarCliente(int id, String nombre, String apellido, String documento, String telefono, String email, String domicilio) {
        if (id <= 0) return "Seleccione un cliente.";
        if (nombre.isEmpty() || apellido.isEmpty() || documento.isEmpty() || telefono.isEmpty() || email.isEmpty() || domicilio.isEmpty())
            return "Todos los campos son obligatorios.";
        
        if (!esSoloLetras(nombre)) return "El nombre no puede contener números ni caracteres especiales.";
        if (nombre.length() < 3 || nombre.length() > 20) return "El nombre debe tener entre 3 y 20 caracteres.";
        
        if (!esSoloLetras(apellido)) return "El apellido no puede contener números ni caracteres especiales.";
        if (apellido.length() < 2 || apellido.length() > 20) return "El apellido debe tener entre 2 y 20 caracteres.";
        
        if (!esSoloNumeros(documento)) return "El documento debe contener solo números.";
        if (!esTelefonoValido(telefono)) return "El teléfono contiene caracteres inválidos.";
        if (!emailContieneArroba(email)) return "El email no tiene un formato válido.";

        if (documento.length() < 7 || documento.length() > 8) 
            return "El documento debe tener entre 7 y 8 números.";
        if (telefono.length() < 8 || telefono.length() > 15) 
            return "El teléfono debe tener entre 8 y 15 caracteres.";

        try {
            if (dao.existeDocumento(documento.trim(), id)) return "Documento ya registrado en otro cliente.";
            Cliente c = new Cliente();
            c.setId(id); c.setNombre(nombre); c.setApellido(apellido); c.setDocumento(documento);
            c.setTelefono(telefono); c.setEmail(email); c.setDomicilio(domicilio);
            dao.actualizarCliente(c);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), "Modificó cliente ID: " + id);
            return "";
        } catch (SQLException e) { return "Error de conexión."; }
    }

    public String eliminarCliente(int id) {
        if (id <= 0) return "Seleccione un cliente.";
        try {
            boolean tieneVentas = dao.clienteTieneVentas(id);
            dao.bajaLogicaCliente(id);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), "Baja lógica cliente ID: " + id);
            return tieneVentas ? "Cliente con ventas. Baja lógica aplicada." : "Cliente dado de baja.";
        } catch (SQLException e) { return "Error de conexión."; }
    }

    public ArrayList<Producto> listarProductos(String filtro) {
        try { return dao.listarProductos(filtro); } 
        catch (SQLException e) { return new ArrayList<>(); }
    }

    public String guardarProducto(String codigo, String nombre, String descripcion, String precioTexto, String stockTexto) {
        if (codigo.isEmpty() || nombre.isEmpty() || descripcion.isEmpty() || precioTexto.isEmpty() || stockTexto.isEmpty())
            return "Todos los campos son obligatorios.";
            
        if (codigo.length() < 3 || codigo.length() > 15) return "El código debe tener entre 3 y 15 caracteres.";
        if (nombre.length() < 3 || nombre.length() > 50) return "El nombre debe tener entre 3 y 50 caracteres.";

        double precio; int stock;
        try {
            precio = Double.parseDouble(precioTexto.replace(",", "."));
            stock = Integer.parseInt(stockTexto);
        } catch (NumberFormatException e) { return "Precio o stock inválido."; }
        
        if (precio < 0) return "El precio no puede ser negativo.";
        if (precio > 9999999) return "El precio parece demasiado alto. Verifique.";
        if (stock < 0) return "El stock no puede ser negativo.";
        if (stock > 9999) return "El stock no puede superar las 9999 unidades.";

        try {
            if (dao.existeCodigo(codigo, -1)) return "Código ya existe.";
            Producto p = new Producto();
            p.setCodigo(codigo); p.setNombre(nombre); p.setDescripcion(descripcion);
            p.setPrecio(precio); p.setStock(stock);
            dao.insertarProducto(p);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), "Alta producto: " + nombre);
            return "";
        } catch (SQLException e) { return "Error de conexión."; }
    }

    public String modificarProducto(int id, String codigo, String nombre, String descripcion, String precioTexto, String stockTexto) {
        if (id <= 0) return "Seleccione un producto.";
        if (codigo.isEmpty() || nombre.isEmpty() || descripcion.isEmpty() || precioTexto.isEmpty() || stockTexto.isEmpty())
            return "Todos los campos son obligatorios.";
            
        if (codigo.length() < 3 || codigo.length() > 15) return "El código debe tener entre 3 y 15 caracteres.";
        if (nombre.length() < 3 || nombre.length() > 50) return "El nombre debe tener entre 3 y 50 caracteres.";

        double precio; int stock;
        try {
            precio = Double.parseDouble(precioTexto.replace(",", "."));
            stock = Integer.parseInt(stockTexto);
        } catch (NumberFormatException e) { return "Precio o stock inválido."; }
        
        if (precio < 0) return "El precio no puede ser negativo.";
        if (precio > 9999999) return "El precio parece demasiado alto. Verifique.";
        if (stock < 0) return "El stock no puede ser negativo.";
        if (stock > 9999) return "El stock no puede superar las 9999 unidades.";

        try {
            if (dao.existeCodigo(codigo, id)) return "Código ya existe en otro producto.";
            Producto p = new Producto();
            p.setId(id); p.setCodigo(codigo); p.setNombre(nombre); p.setDescripcion(descripcion);
            p.setPrecio(precio); p.setStock(stock);
            dao.actualizarProducto(p);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), "Modificó producto ID: " + id);
            return "";
        } catch (SQLException e) { return "Error de conexión."; }
    }

    public String eliminarProducto(int id) {
        if (id <= 0) return "Seleccione un producto.";
        try {
            boolean tieneVentas = dao.productoTieneVentas(id);
            dao.bajaLogicaProducto(id);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), "Baja lógica producto ID: " + id);
            return tieneVentas ? "Producto con ventas. Baja lógica aplicada." : "Producto dado de baja.";
        } catch (SQLException e) { return "Error de conexión."; }
    }

    public String registrarVenta(int clienteId, ArrayList<DetalleVenta> carrito) {
        if (clienteId <= 0 || carrito == null || carrito.isEmpty()) return "Datos de venta incompletos.";
        try {
            Cliente cli = dao.buscarClientePorId(clienteId);
            if (cli == null || !cli.isActivo()) return "Cliente inactivo.";

            Venta v = new Venta();
            v.setClienteId(clienteId);
            v.setFecha(fechaDeHoy());

            for (int i = 0; i < carrito.size(); i++) {
                DetalleVenta item = carrito.get(i);
                if (item.getCantidad() <= 0) return "Cantidad inválida.";
                Producto p = dao.buscarProductoPorId(item.getProductoId());
                if (p == null || !p.isActivo()) return "Producto inactivo.";
                if (p.getStock() < item.getCantidad()) return "Stock insuficiente para: " + p.getNombre();
                v.agregarDetalle(new DetalleVenta(p.getId(), item.getCantidad(), p.getPrecio()));
            }
            ultimaVentaId = dao.registrarVenta(v);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), "Venta registrada al cliente: " + cli.getNombre() + " " + cli.getApellido() + ". Total: $" + v.getTotal());
            return "";
        } catch (SQLException e) { return "Error de conexión."; }
    }

    public int getUltimaVentaId() {
        return ultimaVentaId;
    }

    public ArrayList<Venta> listarVentas() {
        try { return dao.listarVentas(); } catch (SQLException e) { return new ArrayList<>(); }
    }

    public ArrayList<DetalleVenta> listarDetalle(int ventaId) {
        try { return dao.listarDetalle(ventaId); } catch (SQLException e) { return new ArrayList<>(); }
    }

    private String fechaDeHoy() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        int anio = cal.get(java.util.Calendar.YEAR);
        int mes = cal.get(java.util.Calendar.MONTH) + 1;
        int dia = cal.get(java.util.Calendar.DAY_OF_MONTH);
        return anio + "-" + (mes < 10 ? "0" : "") + mes + "-" + (dia < 10 ? "0" : "") + dia;
    }

    public String cambiarEstadoUsuario(String usuario, boolean estadoActual) {
        boolean nuevoEstado = !estadoActual;
        try {
            dao.cambiarEstadoUsuario(usuario, nuevoEstado);
            dao.registrarMovimiento(usuarioLogueado.getNombreUsuario(), 
                "Cambió estado de " + usuario + " a " + (nuevoEstado ? "Activo" : "Inactivo"));
            return "";
        } catch (SQLException e) {
            return "No se pudo cambiar el estado.";
        }
    }

    public ArrayList<Usuario> listarUsuarios() {
        try { 
            return dao.listarUsuarios(); 
        } catch (SQLException e) { 
            return new ArrayList<>(); 
        }
    }

    public ArrayList<String[]> listarAuditoria() {
        try {
            return dao.listarAuditoria();
        } catch (SQLException e) {
            return new ArrayList<>();
        }
    }

    private boolean esSoloLetras(String texto) {
        return texto.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");
    }

    private boolean esSoloNumeros(String texto) {
        return texto.matches("^[0-9]+$");
    }

    private boolean esTelefonoValido(String texto) {
        return texto.matches("^[0-9\\-\\+\\s\\(\\)]+$");
    }

    private boolean emailContieneArroba(String email) {
        int arroba = email.indexOf('@');
        if (arroba <= 0) return false;
        int punto = email.indexOf('.', arroba);
        return punto > arroba + 1 && punto < email.length() - 1;
    }
}