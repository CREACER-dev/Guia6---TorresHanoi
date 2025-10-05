package common;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class solicitar {

    public solicitar() {
        throw new UnsupportedOperationException("La clase \"solicitar\" es utilitaria, no se puede instanciar");
    }

    public static String datoString(JPanel jPanel1, String mensaje, String titulo) {
        return JOptionPane.showInputDialog(jPanel1, mensaje, titulo, JOptionPane.QUESTION_MESSAGE);
    }

    public static int datoInteger(JPanel jPanel1, String mensaje, String titulo) {
        int aux = Integer.MIN_VALUE;
        while (true) {
            try {
                String temp = JOptionPane.showInputDialog(jPanel1, mensaje, titulo, JOptionPane.QUESTION_MESSAGE);
                if (temp != null) {
                    return Integer.parseInt(temp);
                } else {
                    break;
                }
            } catch (NumberFormatException ex) {
                mostrar.error(jPanel1, "El dato ingresado no es numérico.");
            }
        }
        return aux;
    }

    public static String datoOption(JPanel jPanel1, String mensaje, String[] options) {
        int select = JOptionPane.showOptionDialog(jPanel1, mensaje, "Seleccione", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[options.length - 1]);
        return (select < 0 ? null : options[select]);
    }

    public static boolean confirmacion(JPanel jPanel1, String mensaje) {
        int option = JOptionPane.showConfirmDialog(jPanel1, mensaje, "Seleccione", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (option == 0) {
            return true;
        } else {
            return false;
        }
    }
}