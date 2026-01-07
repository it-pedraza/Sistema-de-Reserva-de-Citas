package main;



/**
 *
 * @author itbel
 */
public class login extends javax.swing.JFrame {

    public login() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panLogin = new javax.swing.JPanel();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblContrasena = new javax.swing.JLabel();
        pswContrasena = new javax.swing.JPasswordField();
        btnIniciar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panLogin.setMinimumSize(new java.awt.Dimension(400, 300));
        panLogin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblCorreo.setText("Correo");
        panLogin.add(lblCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 70, 37, -1));
        panLogin.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 90, 130, -1));

        lblContrasena.setText("Contraseña");
        panLogin.add(lblContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, -1, -1));
        panLogin.add(pswContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, 130, -1));

        btnIniciar.setText("Iniciar sesión");
        panLogin.add(btnIniciar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 180, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        // 1. Configurar FlatLaf antes de crear la interfaz
        try {
            // Puedes usar FlatLightLaf.setup() para el tema claro
            com.formdev.flatlaf.FlatDarkLaf.setup(); 
        } catch (Exception ex) {
            System.err.println("Fallo al inicializar FlatLaf: " + ex.getMessage());
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIniciar;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JPanel panLogin;
    private javax.swing.JPasswordField pswContrasena;
    private javax.swing.JTextField txtCorreo;
    // End of variables declaration//GEN-END:variables
}
