package vista;

/**
 * @author IAN-B
 * @version ZX
 * Frame que muestra las ventas y el contenido de las mismas
 */

import controlador.Controlador;
import modelo.DetalleVenta;
import modelo.Venta;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;


public class FrmConsultaVentas extends javax.swing.JFrame {

        private Controlador controlador = new Controlador();

    public FrmConsultaVentas () {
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
        setTitle("Consulta de Ventas");
        
        jTable1.setDefaultEditor(Object.class, null);
        jTable2.setDefaultEditor(Object.class, null);
        
        cargarVentas();
        
        jTable1.getSelectionModel().addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                if (!evt.getValueIsAdjusting()) {
                    cargarDetalle();
                }
            }
        });
    }
    
    private void cargarVentas() {
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0);
        
        ArrayList<Venta> lista = controlador.listarVentas();
        for (int i = 0; i < lista.size(); i++) {
            Venta v = lista.get(i);
            modelo.addRow(new Object[]{
                v.getId(), 
                v.getFecha(), 
                v.getClienteId(), 
                v.getTotal()
            });
        }
        ((DefaultTableModel) jTable2.getModel()).setRowCount(0);
    }
    
    private void cargarDetalle() {
        int fila = jTable1.getSelectedRow();
        if (fila < 0) return;
        int ventaId = (int) jTable1.getValueAt(fila, 0);
        ArrayList<DetalleVenta> lista = controlador.listarDetalle(ventaId);

        DefaultTableModel modelo = (DefaultTableModel) jTable2.getModel();
        modelo.setRowCount(0);
        
        for (int i = 0; i < lista.size(); i++) {
            DetalleVenta d = lista.get(i);
            modelo.addRow(new Object[]{
                d.getProductoId(), 
                d.getCantidad(), 
                d.getPrecioUnitario(), 
                d.getSubtotal()
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Fecha", "Cliente", "Total"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Producto (id)", "Cantidad", "Precio Unitario", "Subtotal"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 764, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 266, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    // End of variables declaration//GEN-END:variables
}
