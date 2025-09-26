import javax.swing.*;

public class Login {

    // Datos predefinidos
    private static final String USUARIO = "admin";
    private static final String PASSWORD = "1234";

    // Método para validar credenciales
    public static boolean validar(String user, String pass) {
        return USUARIO.equals(user) && PASSWORD.equals(pass);
    }

    // Método principal con JOptionPane
    public static void main(String[] args) {
        String user = JOptionPane.showInputDialog("Ingrese usuario:");
        String pass = JOptionPane.showInputDialog("Ingrese contraseña:");

        if (validar(user, pass)) {
            JOptionPane.showMessageDialog(null, "✅ Bienvenido " + user + "!");
        } else {
            JOptionPane.showMessageDialog(null, "❌ Usuario o contraseña incorrectos.");
        }
    }
}
