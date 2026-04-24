package sistemausuarios;

public class MenuPrincipal extends javax.swing.JFrame {

    public MenuPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);
        jMenuItem2.addActionListener(this::jMenuItem2ActionPerformed);
        jMenuItem3.addActionListener(this::jMenuItem3ActionPerformed);
    }

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {
        MantenimientoUsuarios dialog = new MantenimientoUsuarios(this, true);
        dialog.setVisible(true);
    }

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {
        ReinicioClave dialog = new ReinicioClave(this, true);
        dialog.setVisible(true);
    }

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {
        Login login = new Login();
        login.setVisible(true);
        this.dispose();
    }

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem3 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jMenu1.setText("Gestión");

        jMenuItem1.setText("Mantenimiento de Usuarios");
        jMenuItem1.setName("itemUsuarios"); // NOI18N
        jMenu1.add(jMenuItem1);

        jMenuItem2.setText("Reinicio de Clave");
        jMenuItem2.setToolTipText("");
        jMenuItem2.setName("itemClave"); // NOI18N
        jMenu1.add(jMenuItem2);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Sesión");
        jMenu2.setToolTipText("");
        jMenu2.setName(""); // NOI18N

        jMenuItem3.setText("Cerrar Sesión");
        jMenuItem3.setName("itemCerrarSesion"); // NOI18N
        jMenu2.add(jMenuItem3);

        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 277, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    // End of variables declaration//GEN-END:variables
}