package datos;

/**
 * @author IAN-B
 * @version ZX
 * DAO encargado de pasar la información entre la base de datos y la app
 */

import modelo.Cliente;
import modelo.DetalleVenta;
import modelo.Producto;
import modelo.Usuario;
import modelo.Venta;

import java.sql.*;
import java.util.ArrayList;

public class DAO {

    // ===================== USUARIOS =====================

    public Usuario validarUsuario(String usuario, String clave) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT * FROM usuario WHERE nombre_usuario=? AND clave=? AND activo=1");
        ps.setString(1, usuario);
        ps.setString(2, clave);
        ResultSet rs = ps.executeQuery();
        Usuario u = null;
        if (rs.next()) {
            u = new Usuario(rs.getString("nombre_usuario"), rs.getString("clave"), rs.getString("rol"));
            u.setId(rs.getInt("id"));
        }
        rs.close(); ps.close(); c.close();
        return u; 
    }

    public boolean existeUsuario(String usuario) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM usuario WHERE nombre_usuario=?");
        ps.setString(1, usuario);
        ResultSet rs = ps.executeQuery();
        rs.next();
        int cantidad = rs.getInt(1);
        rs.close(); ps.close(); c.close();
        return cantidad > 0;
    }

    public void insertarUsuario(Usuario u) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("INSERT INTO usuario (nombre_usuario, clave, rol, apellido, documento, fecha_registro) VALUES (?,?,?,?,?, NOW())");
        ps.setString(1, u.getNombreUsuario());
        ps.setString(2, u.getClave());
        ps.setString(3, u.getRol());
        ps.setString(4, u.getApellido()); 
        ps.setString(5, u.getDocumento());
        ps.executeUpdate();
        ps.close(); c.close();
    }

    public void registrarMovimiento(String usuario, String accion) {
        try {
            Connection c = Conexion.abrir();
            PreparedStatement ps = c.prepareStatement("INSERT INTO auditoria (usuario, accion) VALUES (?,?)");
            ps.setString(1, usuario);
            ps.setString(2, accion);
            ps.executeUpdate();
            ps.close(); c.close();
        } catch (SQLException e) {
            System.out.println("Error auditoria: " + e.getMessage());
        }
    }

    public ArrayList<Usuario> listarUsuarios() throws SQLException {
        ArrayList<Usuario> lista = new ArrayList<>();
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT * FROM usuario ORDER BY id");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Usuario u = new Usuario(rs.getString("nombre_usuario"), rs.getString("clave"), rs.getString("rol"));
            u.setId(rs.getInt("id"));
            u.setActivo(rs.getBoolean("activo"));
            u.setFechaRegistro(rs.getString("fecha_registro"));
            u.setApellido(rs.getString("apellido"));
            u.setDocumento(rs.getString("documento"));
            lista.add(u);
        }
        rs.close(); ps.close(); c.close();
        return lista;
    }

    public void cambiarEstadoUsuario(String nombreUsuario, boolean nuevoEstado) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("UPDATE usuario SET activo=? WHERE nombre_usuario=?");
        ps.setBoolean(1, nuevoEstado);
        ps.setString(2, nombreUsuario);
        ps.executeUpdate();
        ps.close(); c.close();
    }

    // ===================== CLIENTES =====================

    public ArrayList<Cliente> listarClientes(String filtro) throws SQLException {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql;
        if (filtro == null || filtro.isEmpty()) {
            sql = "SELECT * FROM cliente WHERE activo=1 ORDER BY apellido, nombre";
        } else {
            sql = "SELECT * FROM cliente WHERE activo=1 AND (documento LIKE ? OR apellido LIKE ? OR nombre LIKE ?) ORDER BY apellido, nombre";
        }
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement(sql);
        if (filtro != null && !filtro.isEmpty()) {
            String patron = "%" + filtro + "%";
            ps.setString(1, patron); ps.setString(2, patron); ps.setString(3, patron);
        }
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new Cliente(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"), rs.getString("documento"), rs.getString("telefono"), rs.getString("email"), rs.getString("domicilio"), rs.getBoolean("activo")));
        }
        rs.close(); ps.close(); c.close();
        return lista;
    }

    public Cliente buscarClientePorId(int id) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT * FROM cliente WHERE id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Cliente cli = null;
        if (rs.next()) {
            cli = new Cliente(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"), rs.getString("documento"), rs.getString("telefono"), rs.getString("email"), rs.getString("domicilio"), rs.getBoolean("activo"));
        }
        rs.close(); ps.close(); c.close();
        return cli;
    }

    public boolean existeDocumento(String documento, int idExcluir) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM cliente WHERE documento=? AND id<>?");
        ps.setString(1, documento); ps.setInt(2, idExcluir);
        ResultSet rs = ps.executeQuery(); rs.next();
        int cantidad = rs.getInt(1);
        rs.close(); ps.close(); c.close();
        return cantidad > 0;
    }

    public void insertarCliente(Cliente cli) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("INSERT INTO cliente (nombre, apellido, documento, telefono, email, domicilio, activo) VALUES (?,?,?,?,?,?,1)");
        ps.setString(1, cli.getNombre()); ps.setString(2, cli.getApellido()); ps.setString(3, cli.getDocumento());
        ps.setString(4, cli.getTelefono()); ps.setString(5, cli.getEmail()); ps.setString(6, cli.getDomicilio());
        ps.executeUpdate(); ps.close(); c.close();
    }

    public void actualizarCliente(Cliente cli) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("UPDATE cliente SET nombre=?, apellido=?, documento=?, telefono=?, email=?, domicilio=? WHERE id=?");
        ps.setString(1, cli.getNombre()); ps.setString(2, cli.getApellido()); ps.setString(3, cli.getDocumento());
        ps.setString(4, cli.getTelefono()); ps.setString(5, cli.getEmail()); ps.setString(6, cli.getDomicilio());
        ps.setInt(7, cli.getId());
        ps.executeUpdate(); ps.close(); c.close();
    }

    public void bajaLogicaCliente(int id) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("UPDATE cliente SET activo=0 WHERE id=?");
        ps.setInt(1, id); ps.executeUpdate(); ps.close(); c.close();
    }

    public boolean clienteTieneVentas(int id) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM venta WHERE cliente_id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery(); rs.next();
        int cantidad = rs.getInt(1);
        rs.close(); ps.close(); c.close();
        return cantidad > 0;
    }

    // ===================== PRODUCTOS =====================

    public ArrayList<Producto> listarProductos(String filtro) throws SQLException {
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = (filtro == null || filtro.isEmpty()) 
            ? "SELECT * FROM producto WHERE activo=1 ORDER BY nombre"
            : "SELECT * FROM producto WHERE activo=1 AND (codigo LIKE ? OR nombre LIKE ?) ORDER BY nombre";
        
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement(sql);
        if (filtro != null && !filtro.isEmpty()) {
            String patron = "%" + filtro + "%";
            ps.setString(1, patron); ps.setString(2, patron);
        }
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new Producto(rs.getInt("id"), rs.getString("codigo"), rs.getString("nombre"), rs.getString("descripcion"), rs.getDouble("precio"), rs.getInt("stock"), rs.getBoolean("activo")));
        }
        rs.close(); ps.close(); c.close();
        return lista;
    }

    public Producto buscarProductoPorId(int id) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT * FROM producto WHERE id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Producto p = null;
        if (rs.next()) {
            p = new Producto(rs.getInt("id"), rs.getString("codigo"), rs.getString("nombre"), rs.getString("descripcion"), rs.getDouble("precio"), rs.getInt("stock"), rs.getBoolean("activo"));
        }
        rs.close(); ps.close(); c.close();
        return p;
    }

    public boolean existeCodigo(String codigo, int idExcluir) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM producto WHERE codigo=? AND id<>?");
        ps.setString(1, codigo); ps.setInt(2, idExcluir);
        ResultSet rs = ps.executeQuery(); rs.next();
        int cantidad = rs.getInt(1);
        rs.close(); ps.close(); c.close();
        return cantidad > 0;
    }

    public void insertarProducto(Producto p) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("INSERT INTO producto (codigo, nombre, descripcion, precio, stock, activo) VALUES (?,?,?,?,?,1)");
        ps.setString(1, p.getCodigo()); ps.setString(2, p.getNombre()); ps.setString(3, p.getDescripcion());
        ps.setDouble(4, p.getPrecio()); ps.setInt(5, p.getStock());
        ps.executeUpdate(); ps.close(); c.close();
    }

    public void actualizarProducto(Producto p) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("UPDATE producto SET codigo=?, nombre=?, descripcion=?, precio=?, stock=? WHERE id=?");
        ps.setString(1, p.getCodigo()); ps.setString(2, p.getNombre()); ps.setString(3, p.getDescripcion());
        ps.setDouble(4, p.getPrecio()); ps.setInt(5, p.getStock()); ps.setInt(6, p.getId());
        ps.executeUpdate(); ps.close(); c.close();
    }

    public void bajaLogicaProducto(int id) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("UPDATE producto SET activo=0 WHERE id=?");
        ps.setInt(1, id); ps.executeUpdate(); ps.close(); c.close();
    }

    public boolean productoTieneVentas(int id) throws SQLException {
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM detalle_venta WHERE producto_id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery(); rs.next();
        int cantidad = rs.getInt(1);
        rs.close(); ps.close(); c.close();
        return cantidad > 0;
    }

    // ===================== VENTAS =====================

    public int registrarVenta(Venta v) throws SQLException {
        Connection c = Conexion.abrir();
        c.setAutoCommit(false);
        try {
            PreparedStatement psVenta = c.prepareStatement("INSERT INTO venta (fecha, cliente_id, total) VALUES (?,?,?)", Statement.RETURN_GENERATED_KEYS);
            psVenta.setString(1, v.getFecha()); psVenta.setInt(2, v.getClienteId()); psVenta.setDouble(3, v.getTotal());
            psVenta.executeUpdate();
            ResultSet rsId = psVenta.getGeneratedKeys(); rsId.next();
            int ventaId = rsId.getInt(1);
            rsId.close(); psVenta.close();

            for (int i = 0; i < v.getDetalles().size(); i++) {
                DetalleVenta d = v.getDetalles().get(i);
                PreparedStatement psDet = c.prepareStatement("INSERT INTO detalle_venta (venta_id, producto_id, cantidad, precio_unitario, subtotal) VALUES (?,?,?,?,?)");
                psDet.setInt(1, ventaId); psDet.setInt(2, d.getProductoId()); psDet.setInt(3, d.getCantidad());
                psDet.setDouble(4, d.getPrecioUnitario()); psDet.setDouble(5, d.getSubtotal());
                psDet.executeUpdate(); psDet.close();

                PreparedStatement psStock = c.prepareStatement("UPDATE producto SET stock = stock - ? WHERE id=?");
                psStock.setInt(1, d.getCantidad()); psStock.setInt(2, d.getProductoId());
                psStock.executeUpdate(); psStock.close();
            }
            c.commit();
            return ventaId;
        } catch (SQLException e) {
            c.rollback(); throw e;
        } finally {
            c.setAutoCommit(true); c.close();
        }
    }

    public ArrayList<Venta> listarVentas() throws SQLException {
        ArrayList<Venta> lista = new ArrayList<>();
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT * FROM venta ORDER BY fecha DESC, id DESC");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Venta v = new Venta();
            v.setId(rs.getInt("id")); v.setFecha(rs.getString("fecha"));
            v.setClienteId(rs.getInt("cliente_id")); v.setTotal(rs.getDouble("total"));
            lista.add(v);
        }
        rs.close(); ps.close(); c.close();
        return lista;
    }

    public ArrayList<DetalleVenta> listarDetalle(int ventaId) throws SQLException {
        ArrayList<DetalleVenta> lista = new ArrayList<>();
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT * FROM detalle_venta WHERE venta_id=?");
        ps.setInt(1, ventaId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(new DetalleVenta(rs.getInt("producto_id"), rs.getInt("cantidad"), rs.getDouble("precio_unitario")));
        }
        rs.close(); ps.close(); c.close();
        return lista;
    }

    public ArrayList<String[]> listarAuditoria() throws SQLException {
        ArrayList<String[]> lista = new ArrayList<>();
        Connection c = Conexion.abrir();
        PreparedStatement ps = c.prepareStatement("SELECT usuario, accion, fecha_hora FROM auditoria ORDER BY id DESC LIMIT 100");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String[] fila = new String[3];
            fila[0] = rs.getString("usuario");
            fila[1] = rs.getString("accion");
            fila[2] = rs.getString("fecha_hora");
            lista.add(fila);
        }
        rs.close(); ps.close(); c.close();
        return lista;
    }
}