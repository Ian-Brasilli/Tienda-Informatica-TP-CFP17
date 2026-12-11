package vista;

/**
 * @author IAN-B
 * @version ZX
 * Frame que muestra los clientes y permite modificar sus datos
 */

import modelo.Cliente;
import controlador.Controlador;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class FrmCliente extends javax.swing.JFrame {
    
    private Controlador controlador = new Controlador();
    private int idSeleccionado = -1;
    private DefaultTableModel modeloTabla;
    
    public FrmCliente() {
        initComponents();
        
        ((javax.swing.JPanel) this.getContentPane()).setOpaque(false);
        FondoPanel fondo = new FondoPanel();
        fondo.setLayout(new java.awt.BorderLayout());
        fondo.add(this.getContentPane(), java.awt.BorderLayout.CENTER);
        this.setContentPane(fondo);
        
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Gestión de Clientes");
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Gestión de Clientes");
        
        modeloTabla = (DefaultTableModel) jTable1.getModel();
        jTable1.getSelectionModel().addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                if (!evt.getValueIsAdjusting()) {
                    seleccionarFila();
                }
            }
        });
        
        cargarTabla("");
    }
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        TXNombre = new javax.swing.JTextField();
        TXDocumento = new javax.swing.JTextField();
        TXEmail = new javax.swing.JTextField();
        TXApellido = new javax.swing.JTextField();
        TXTelefono = new javax.swing.JTextField();
        TXDomicilio = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        TXBuscar = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        jLabel1.setForeground(new java.awt.Color(255, 255, 0));
        jLabel1.setText("Nombre:");

        jLabel2.setForeground(new java.awt.Color(255, 255, 0));
        jLabel2.setText("Documento:");

        jLabel3.setForeground(new java.awt.Color(255, 255, 0));
        jLabel3.setText("Email:");

        jLabel4.setForeground(new java.awt.Color(255, 255, 0));
        jLabel4.setText("Apellido:");

        jLabel5.setForeground(new java.awt.Color(255, 255, 0));
        jLabel5.setText("Telefono:");

        jLabel6.setForeground(new java.awt.Color(255, 255, 0));
        jLabel6.setText("Domicilio:");

        TXNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXNombreActionPerformed(evt);
            }
        });

        TXDocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXDocumentoActionPerformed(evt);
            }
        });

        TXDomicilio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXDomicilioActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Documento", "Email", "Domicilio", "Nombre", "Apellido", "Telefono"
            }
        ));
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(3).setResizable(false);
            jTable1.getColumnModel().getColumn(5).setResizable(false);
        }

        TXBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TXBuscarActionPerformed(evt);
            }
        });

        jLabel7.setText("Buscar:");

        jButton1.setText("Buscar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("LImpiar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Nuevo");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("Guardar");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("Modificar");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("Eliminar");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING))
                .addGap(70, 70, 70)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(TXEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addGap(62, 62, 62)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TXApellido, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXTelefono, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXDomicilio, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(53, 53, 53))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(TXBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, 194, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton6)
                .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4)
                    .addComponent(TXNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5)
                    .addComponent(TXDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel6)
                    .addComponent(TXEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXDomicilio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TXBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3)
                    .addComponent(jButton4)
                    .addComponent(jButton5)
                    .addComponent(jButton6))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    
    
    private void seleccionarFila() {
        int fila = jTable1.getSelectedRow();
        if (fila < 0) return;
        
        idSeleccionado = (int) modeloTabla.getValueAt(fila, 0);
        
        TXNombre.setText((String) modeloTabla.getValueAt(fila, 4)); // Nombre
        TXDocumento.setText((String) modeloTabla.getValueAt(fila, 1)); // Documento
        TXEmail.setText((String) modeloTabla.getValueAt(fila, 2)); // Email
        TXApellido.setText((String) modeloTabla.getValueAt(fila, 5)); // Apellido
        TXDomicilio.setText((String) modeloTabla.getValueAt(fila, 3)); // Domicilio
        TXTelefono.setText((String) modeloTabla.getValueAt(fila, 6)); // Teléfono
    }

        private void cargarTabla(String filtro) {
        ArrayList<Cliente> lista = controlador.listarClientes(filtro);
        modeloTabla.setRowCount(0); 
        
        for (int i = 0; i < lista.size(); i++) {
            Cliente c = lista.get(i);
            modeloTabla.addRow(new Object[]{
                c.getId(), 
                c.getDocumento(), 
                c.getEmail(), 
                c.getDomicilio(),
                c.getNombre(), 
                c.getApellido(),
                c.getTelefono() 
            });
        }
    }

    private void limpiarCampos() {
        idSeleccionado = -1;
        TXNombre.setText("");
        TXDocumento.setText("");
        TXEmail.setText("");
        TXApellido.setText("");
        TXTelefono.setText("");
        TXDomicilio.setText("");
        jTable1.clearSelection();
    }
    
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        cargarTabla(TXBuscar.getText().trim());
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        TXBuscar.setText(""); // Limpiar buscador
        limpiarCampos();
        cargarTabla("");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        limpiarCampos();
        TXNombre.requestFocus();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
                                       
        String resultado = controlador.guardarCliente(
                TXNombre.getText(), 
                TXApellido.getText(), 
                TXDocumento.getText(), 
                TXTelefono.getText(), 
                TXEmail.getText(), 
                TXDomicilio.getText()  
        );

        if (resultado.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cliente registrado correctamente.");
            limpiarCampos();
            cargarTabla("");
        } else {
            JOptionPane.showMessageDialog(this, resultado, "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
                                        
        String resultado = controlador.modificarCliente(idSeleccionado,
                TXNombre.getText(),
                TXApellido.getText(),
                TXDocumento.getText(),
                TXTelefono.getText(), 
                TXEmail.getText(), 
                TXDomicilio.getText()  
        );

        if (resultado.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cliente modificado correctamente.");
            limpiarCampos();
            cargarTabla("");
        } else {
            JOptionPane.showMessageDialog(this, resultado, "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
              
        if (idSeleccionado <= 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla.");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Confirma la baja del cliente seleccionado?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) return;

        String resultado = controlador.eliminarCliente(idSeleccionado);
        JOptionPane.showMessageDialog(this, resultado);
        limpiarCampos();
        cargarTabla("");
    }//GEN-LAST:event_jButton6ActionPerformed

    private void TXBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXBuscarActionPerformed

    private void TXNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXNombreActionPerformed

    private void TXDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXDocumentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXDocumentoActionPerformed

    private void TXDomicilioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXDomicilioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXDomicilioActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TXApellido;
    private javax.swing.JTextField TXBuscar;
    private javax.swing.JTextField TXDocumento;
    private javax.swing.JTextField TXDomicilio;
    private javax.swing.JTextField TXEmail;
    private javax.swing.JTextField TXNombre;
    private javax.swing.JTextField TXTelefono;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

}
