package common;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class mostrar {
    
    public mostrar() {
        throw new UnsupportedOperationException("La clase \"mostrar\" es utilitaria, no se puede instanciar");
    }

    public static void alerta(JPanel jPanel1, String mensaje) {
        JOptionPane.showMessageDialog(jPanel1, mensaje, "¡Alerta!", JOptionPane.WARNING_MESSAGE, null);
    }
    
    public static void error(JPanel jPanel1, String mensaje) {
        JOptionPane.showMessageDialog(jPanel1, mensaje, "Error", JOptionPane.ERROR_MESSAGE, null);
    }
    
    public static void informacion(JPanel jPanel1, String mensaje) {
        JOptionPane.showMessageDialog(jPanel1, mensaje, "Informamos", JOptionPane.INFORMATION_MESSAGE, null);
    }
}
