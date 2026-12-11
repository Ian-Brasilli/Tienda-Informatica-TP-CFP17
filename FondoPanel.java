package vista;

/**
 * @author IAN-B
 * @version ZX
 * Clase que setea la imagen de fondo de toda la app
 */

import javax.swing.*;
import java.awt.*;

public class FondoPanel extends JPanel {
    private Image imagen;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); 
        
        try {
            imagen = new ImageIcon(getClass().getResource("/recursos/fondo.jpg")).getImage();
            g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
        } catch (Exception e) {
        }
    }
}