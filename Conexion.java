package datos;

/**
 * @author IAN-B
 * @version ZX
 * Archivo de conexión a la base de datos
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/tienda_informatica?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO = "root"; 
    private static final String CLAVE = ""; // 

    public static Connection abrir() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Falta el driver de MySQL.");
        }
        
        try {
            return DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (SQLException e) {
            // ESTO VA A MOSTRAR EL ERROR EXACTO EN UN CARTEL
            javax.swing.JOptionPane.showMessageDialog(null, "ERROR REAL DE MYSQL:\n" + e.getMessage());
            throw e;
        }
    }
}