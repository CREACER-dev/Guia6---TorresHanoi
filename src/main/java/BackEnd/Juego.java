package BackEnd;

import common.*;
import javax.swing.JPanel;

public class Juego {

    private int cantidadDiscos;

    public Juego(JPanel jPanel1) {
        while (true) {
            cantidadDiscos = solicitar.datoInteger(jPanel1, "Ingrese la cantidad de discos", "Ingrese cantidad");
            if (cantidadDiscos == Integer.MIN_VALUE) {
                String option = solicitar.datoOption(jPanel1, "La cantidad de discos es obligatoria.\n¿Desea cerrar el aplicativo?", new String[] {"Sí", "No"});
                if (option.equals("Sí")) {
                    mostrar.informacion(jPanel1, "El programa se cerrará...");
                    System.exit(0);
                }
            } else {
                break;
            }
        }
    }
}
