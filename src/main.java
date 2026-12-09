import vista.LoginView;

public class main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new LoginView().setVisible(true);
        });

    }
}