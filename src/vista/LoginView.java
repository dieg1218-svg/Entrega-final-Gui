package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JSeparator;
import javax.swing.JTextField;

public class LoginView extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;

    public LoginView() {

        setTitle("INICIO DE SESIÓN");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Color de fondo
        getContentPane().setBackground(
                new Color(245, 245, 220));

        // ===== LOGO =====
        ImageIcon imagen = new ImageIcon(
                getClass().getResource("/imagenes/logo.png"));

        Image imagenEscalada = imagen.getImage().getScaledInstance(
                80,
                80,
                Image.SCALE_SMOOTH);

        JLabel lblLogo = new JLabel(
                new ImageIcon(imagenEscalada));

        lblLogo.setBounds(205, 40, 80, 80);

        add(lblLogo);

        // ===== TÍTULO =====
        JLabel lblTitulo =
                new JLabel("MARTÍNEZ CAPITAL");

        lblTitulo.setFont(
                new Font("Arial", Font.BOLD, 24));

        lblTitulo.setForeground(
                new Color(15, 76, 92));

        lblTitulo.setBounds(
                105, 125, 300, 35);

        add(lblTitulo);

        // ===== ESLOGAN =====
        JLabel lblEslogan =
                new JLabel(
                "Financiamos tus metas con confianza");

        lblEslogan.setBounds(
                145, 160, 250, 20);

        add(lblEslogan);

        // ===== LÍNEA =====
        JSeparator linea = new JSeparator();

        linea.setBounds(
                95, 200, 300, 10);

        add(linea);

        // ===== USUARIO =====
        JLabel lblUsuario =
                new JLabel("Usuario");

        lblUsuario.setBounds(
                95, 220, 100, 20);

        add(lblUsuario);

        txtUsuario = new JTextField();

        txtUsuario.setBounds(
                95, 245, 300, 30);

        add(txtUsuario);

        // ===== CONTRASEÑA =====
        JLabel lblPassword =
                new JLabel("Contraseña");

        lblPassword.setBounds(
                95, 295, 100, 20);

        add(lblPassword);

        txtPassword = new JPasswordField();

        txtPassword.setBounds(
                95, 320, 300, 30);

        add(txtPassword);

        // ===== BOTÓN =====
        btnIngresar =
                new JButton("INICIAR SESIÓN");

        btnIngresar.setBounds(
                170, 390, 160, 35);

        btnIngresar.setBackground(
                new Color(15, 76, 92));

        btnIngresar.setForeground(
                Color.WHITE);

        btnIngresar.setFocusPainted(false);

        btnIngresar.addActionListener(e -> {

            String usuario =
                    txtUsuario.getText();

            String contraseña =
                    String.valueOf(
                            txtPassword.getPassword());

            if (usuario.equals("Admin1")
                    && contraseña.equals("Empresa1")) {

                Principalview principal =
                        new Principalview();

                principal.setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario o contraseña incorrectos");

            }
        });

        add(btnIngresar);

        // ===== NOTA INFERIOR =====
        JLabel lblNota =
                new JLabel(
                "Prototipo: no se autentican ni se guardan datos");

        lblNota.setBounds(
                105, 440, 300, 20);

        add(lblNota);
    }

    public JTextField getTxtUsuario() {
        return txtUsuario;
    }

    public JPasswordField getTxtPassword() {
        return txtPassword;
    }

    public JButton getBtnIngresar() {
        return btnIngresar;
    }
}