import javax.swing.*;

public class menu2 extends javax.swing.JFrame {

    private JButton jButton1;
    private JLabel fondoLabel;
   
    public menu2() {
        initComponents();
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setFont(new java.awt.Font("Wide Latin", 0, 14)); // NOI18N
        jButton1.setText("Empezar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(111, 111, 111)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(86, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(184, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );

        jButton1.getAccessibleContext().setAccessibleName("btnInicio");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
          // Cargar imagen de fondo
        ImageIcon fondoIcon = new ImageIcon(getClass().getResource("/imagenes/fondo.png"));
        fondoLabel = new JLabel(fondoIcon);
        fondoLabel.setBounds(0, 0, fondoIcon.getIconWidth(), fondoIcon.getIconHeight());

        // Crear botón
        jButton1 = new JButton();
        jButton1.setFont(new java.awt.Font("Wide Latin", 0, 14));
        jButton1.setText("Empezar");
        jButton1.setBounds(111, 184, 203, 71);

        // Crear panel por capas
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new java.awt.Dimension(fondoIcon.getIconWidth(), fondoIcon.getIconHeight()));

        // Agregar fondo y botón en capas
        layeredPane.add(fondoLabel, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(jButton1, JLayeredPane.PALETTE_LAYER);

        // Usar el panel como contenido
        setContentPane(layeredPane);
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null); // Centrar ventana
    }

    public static void main(String args[]) {
     
  try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() 
         
                new menu2().setVisible(true));
            }
    
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    // End of variables declaration//GEN-END:variables
}
