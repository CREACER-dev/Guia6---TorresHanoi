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
        int aux;
        while (true) {
            aux = Integer.MIN_VALUE;
            try {
                String temp = JOptionPane.showInputDialog(jPanel1, mensaje, titulo, JOptionPane.QUESTION_MESSAGE);
                if (temp == null) {
                    break;
                }
                aux = Integer.parseInt(temp);
                if (!validar.valorEnIntervalo(3, 5, aux)) {
                    throw new IllegalArgumentException("El número está fuera de rango\nDebe estar entre 3 y 5");
                }
                break;
            } catch (NumberFormatException ex) {
                mostrar.error(jPanel1, "El dato ingresado no es numérico.");
            } catch (IllegalArgumentException ex) {
                mostrar.error(jPanel1, ex.getMessage());
            }
        }
        return aux;
    }

    public static String datoOption(JPanel jPanel1, String mensaje, String[] options) {
        int select = JOptionPane.showOptionDialog(jPanel1, mensaje, "Congratulations", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[options.length - 1]);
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
