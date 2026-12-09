package controlador;

import javax.swing.JOptionPane;
import vista.LoginView;
import vista.Principalview;

public class Logincontroller {

    private LoginView vista;

    public Logincontroller(LoginView vista) {
        this.vista = vista;
    }

    public void validarLogin() {

        String usuario = vista.getTxtUsuario().getText();
        String password = String.valueOf(
                vista.getTxtPassword().getPassword());

        if (usuario.equals("Admin1")
                && password.equals("Empresa1")) {

            Principalview principal = new Principalview();
            principal.setVisible(true);

            vista.dispose();

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Usuario o contraseña incorrectos"
            );
        }
    }
}