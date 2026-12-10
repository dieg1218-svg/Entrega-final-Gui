package vista;

import java.awt.Color;
import java.awt.Desktop;
import java.awt.Font;
import java.net.URI;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Principalview extends JFrame {

    public Principalview() {

        setTitle("MARTÍNEZ CAPITAL");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Colores corporativos
        Color AZUL = new Color(15, 76, 92);
        Color DORADO = new Color(212, 160, 23);
        Color BEIGE = new Color(245, 245, 220);
        Color TEXTO = new Color(43, 43, 43);

        // Apariencia de pestañas
        UIManager.put("TabbedPane.selected", DORADO);

        JTabbedPane pestañas = new JTabbedPane();

        pestañas.setBackground(AZUL);
        pestañas.setForeground(Color.WHITE);
        pestañas.setFont(new Font("Arial", Font.BOLD, 14));

       
        // PESTAÑA QUIÉNES SOMOS
        

        JPanel panelQuienesSomos = new JPanel();
        panelQuienesSomos.setLayout(null);
        panelQuienesSomos.setBackground(BEIGE);

        JLabel tituloQS = new JLabel("Quiénes Somos");
        tituloQS.setBounds(50, 30, 300, 40);
        tituloQS.setFont(new Font("Arial", Font.BOLD, 24));
        tituloQS.setForeground(AZUL);

        JLabel lblMision = new JLabel("MISIÓN");
        lblMision.setBounds(50, 100, 100, 25);
        lblMision.setFont(new Font("Arial", Font.BOLD, 18));
        lblMision.setForeground(DORADO);

        JTextArea txtMision = new JTextArea(
                "Brindar soluciones financieras ágiles, seguras y confiables, "
                + "facilitando el acceso al crédito mediante procesos digitales eficientes que contribuyan al desarrollo personal y económico de nuestros clientes.");

        txtMision.setBounds(50, 130, 750, 80);
        txtMision.setEditable(false);
        txtMision.setBackground(Color.WHITE);
        txtMision.setForeground(TEXTO);
        txtMision.setLineWrap(true);
        txtMision.setWrapStyleWord(true);

        JLabel lblVision = new JLabel("VISIÓN");
        lblVision.setBounds(50, 250, 100, 25);
        lblVision.setFont(new Font("Arial", Font.BOLD, 18));
        lblVision.setForeground(DORADO);

        JTextArea txtVision = new JTextArea(
                "Ser la empresa líder en préstamos digitales, reconocida por la innovación, la excelencia en el servicio y la confianza de nuestros clientes.");

        txtVision.setBounds(50, 280, 750, 80);
        txtVision.setEditable(false);
        txtVision.setBackground(Color.WHITE);
        txtVision.setForeground(TEXTO);
        txtVision.setLineWrap(true);
        txtVision.setWrapStyleWord(true);

        JButton btnVideo = new JButton("VER VIDEO CORPORATIVO");
        btnVideo.setBounds(320, 420, 220, 35);
        btnVideo.setBackground(AZUL);
        btnVideo.setForeground(Color.WHITE);
        btnVideo.setFocusPainted(false);

        btnVideo.addActionListener(e -> {

            try {

                Desktop.getDesktop().browse(
                        new URI("https://youtu.be/HxNOGVkJlIg?si=PrehxHQlFEwyYJpH"));

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "No fue posible abrir el video.");
            }

        });

        panelQuienesSomos.add(tituloQS);
        panelQuienesSomos.add(lblMision);
        panelQuienesSomos.add(txtMision);
        panelQuienesSomos.add(lblVision);
        panelQuienesSomos.add(txtVision);
        panelQuienesSomos.add(btnVideo);

     
        // PESTAÑA REGISTRO CLIENTE
  

        JPanel panelRegistro = new JPanel();
        panelRegistro.setLayout(null);
        panelRegistro.setBackground(BEIGE);

        JLabel tituloRegistro = new JLabel("Registro Cliente");
        tituloRegistro.setBounds(50, 20, 300, 40);
        tituloRegistro.setFont(new Font("Arial", Font.BOLD, 24));
        tituloRegistro.setForeground(AZUL);

        JTextField txtNombre = new JTextField();
        JTextField txtFecha = new JTextField();
        JTextField txtProfesion = new JTextField();

        JTextField txtSalario1 = new JTextField();
        JTextField txtSalario2 = new JTextField();
        JTextField txtSalario3 = new JTextField();

        JTextField txtPromedio = new JTextField();
        txtPromedio.setEditable(false);
        txtPromedio.setBackground(new Color(230, 230, 230));

        JTextField txtResultado = new JTextField();
        txtResultado.setEditable(false);
        txtResultado.setBackground(new Color(230, 230, 230));

        JLabel lblNombre = new JLabel("Primer Nombre");
        lblNombre.setBounds(50, 90, 120, 25);

        txtNombre.setBounds(50, 120, 180, 30);

        JLabel lblFecha = new JLabel("Fecha Nacimiento");
        lblFecha.setBounds(300, 90, 130, 25);

        txtFecha.setBounds(300, 120, 180, 30);

        JLabel lblProfesion = new JLabel("Profesión");
        lblProfesion.setBounds(550, 90, 120, 25);

        txtProfesion.setBounds(550, 120, 180, 30);

        JLabel lblS1 = new JLabel("Salario 1");
        lblS1.setBounds(50, 180, 100, 25);

        txtSalario1.setBounds(50, 210, 180, 30);

        JLabel lblS2 = new JLabel("Salario 2");
        lblS2.setBounds(300, 180, 100, 25);

        txtSalario2.setBounds(300, 210, 180, 30);

        JLabel lblS3 = new JLabel("Salario 3");
        lblS3.setBounds(550, 180, 100, 25);

        txtSalario3.setBounds(550, 210, 180, 30);

        JLabel lblPromedio = new JLabel("Promedio Salarial");
        lblPromedio.setBounds(50, 270, 150, 25);

        txtPromedio.setBounds(50, 300, 180, 30);

        JLabel lblResultado = new JLabel("Resultado del Préstamo");
        lblResultado.setBounds(300, 270, 170, 25);

        txtResultado.setBounds(300, 300, 180, 30);

        JLabel regla =
                new JLabel("Aprobado si el promedio es mayor a $3.000.000");

        regla.setBounds(50, 350, 350, 25);
        regla.setForeground(DORADO);
        regla.setFont(new Font("Arial", Font.BOLD, 13));

        JButton btnCalcular = new JButton("CALCULAR");
        btnCalcular.setBounds(280, 390, 120, 35);
        btnCalcular.setBackground(AZUL);
        btnCalcular.setForeground(Color.WHITE);

        JButton btnGuardar = new JButton("GUARDAR");
        btnGuardar.setBounds(450, 390, 120, 35);
        btnGuardar.setBackground(AZUL);
        btnGuardar.setForeground(Color.WHITE);

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Nombre");
        modelo.addColumn("Fecha Nacimiento");
        modelo.addColumn("Profesión");
        modelo.addColumn("Promedio");
        modelo.addColumn("Resultado");

        JTable tabla = new JTable(modelo);

        tabla.getTableHeader().setBackground(AZUL);
        tabla.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(50, 460, 780, 90);

        btnCalcular.addActionListener(e -> {

            try {

                double s1 = Double.parseDouble(txtSalario1.getText());
                double s2 = Double.parseDouble(txtSalario2.getText());
                double s3 = Double.parseDouble(txtSalario3.getText());

                double promedio = (s1 + s2 + s3) / 3;

                txtPromedio.setText(
                        String.format("%.2f", promedio));

                if (promedio > 3000000) {
                    txtResultado.setText("APROBADO");
                } else {
                    txtResultado.setText("RECHAZADO");
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Ingrese salarios válidos");
            }

        });

        btnGuardar.addActionListener(e -> {

            modelo.addRow(new Object[]{
                txtNombre.getText(),
                txtFecha.getText(),
                txtProfesion.getText(),
                txtPromedio.getText(),
                txtResultado.getText()
            });

            JOptionPane.showMessageDialog(
                    null,
                    "Cliente guardado correctamente");
        });

        panelRegistro.add(tituloRegistro);
        panelRegistro.add(lblNombre);
        panelRegistro.add(txtNombre);
        panelRegistro.add(lblFecha);
        panelRegistro.add(txtFecha);
        panelRegistro.add(lblProfesion);
        panelRegistro.add(txtProfesion);
        panelRegistro.add(lblS1);
        panelRegistro.add(txtSalario1);
        panelRegistro.add(lblS2);
        panelRegistro.add(txtSalario2);
        panelRegistro.add(lblS3);
        panelRegistro.add(txtSalario3);
        panelRegistro.add(lblPromedio);
        panelRegistro.add(txtPromedio);
        panelRegistro.add(lblResultado);
        panelRegistro.add(txtResultado);
        panelRegistro.add(regla);
        panelRegistro.add(btnCalcular);
        panelRegistro.add(btnGuardar);
        panelRegistro.add(scroll);

        
        // PESTAÑA CERRAR SESIÓN
        

        JPanel panelCerrar = new JPanel();
        panelCerrar.setLayout(null);
        panelCerrar.setBackground(BEIGE);

        JLabel lblCerrar =
                new JLabel("¿Está seguro de que desea cerrar sesión?");

        lblCerrar.setBounds(250, 200, 400, 30);
        lblCerrar.setFont(new Font("Arial", Font.BOLD, 18));
        lblCerrar.setForeground(TEXTO);

        JButton btnSi = new JButton("SI");
        btnSi.setBounds(300, 260, 100, 35);
        btnSi.setBackground(AZUL);
        btnSi.setForeground(Color.WHITE);

        JButton btnNo = new JButton("NO");
        btnNo.setBounds(450, 260, 100, 35);
        btnNo.setBackground(DORADO);
        btnNo.setForeground(Color.BLACK);

        btnSi.addActionListener(e -> {

            new LoginView().setVisible(true);
            dispose();

        });

        btnNo.addActionListener(e -> {

            pestañas.setSelectedIndex(0);

        });

        panelCerrar.add(lblCerrar);
        panelCerrar.add(btnSi);
        panelCerrar.add(btnNo);

        // =====================================================

        pestañas.addTab("Quiénes Somos", panelQuienesSomos);
        pestañas.addTab("Registro Cliente", panelRegistro);
        pestañas.addTab("Cerrar Sesión", panelCerrar);

        add(pestañas);
    }
}
