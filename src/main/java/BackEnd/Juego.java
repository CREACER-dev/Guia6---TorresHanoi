package BackEnd;

import common.*;
import PilaListaEnlazada.Pila;
import javax.swing.JPanel;
import java.util.Random;
import java.util.ArrayList;

public class Juego {

    private int cantidadDiscos;
    private Pila<Disco> pilaA;
    private Pila<Disco> pilaB;
    private Pila<Disco> pilaC;
    private ArrayList<String> colors;

    public Juego(JPanel jPanel1) {
        while (true) {
            cantidadDiscos = solicitar.datoInteger(jPanel1, "Ingrese la cantidad de discos", "Ingrese cantidad");
            if (cantidadDiscos == Integer.MIN_VALUE) {
                String option = solicitar.datoOption(jPanel1, "La cantidad de discos es obligatoria.\n¿Desea cerrar el aplicativo?", new String[]{"Sí", "No"});
                if (option.equals("Sí")) {
                    mostrar.informacion(jPanel1, "El programa se cerrará...");
                    System.exit(0);
                }
            } else {
                break;
            }
        }
        inicializarJuego();
        System.out.println(pilaA.peek().getId());
        for (String color : colors) {
            System.out.println(colors.indexOf(color) + " " + color);
        }
    }

    public Pila<Disco> getPilaA() {
        return pilaA;
    }

    public Pila<Disco> getPilaB() {
        return pilaB;
    }

    public Pila<Disco> getPilaC() {
        return pilaC;
    }

    private void inicializarJuego() {
        colors = new ArrayList<>();
        pilaA = new Pila();
        pilaB = new Pila();
        pilaC = new Pila();
        for (int i = 1; i <= cantidadDiscos; i++) {
            String color = generarColor();
            pilaA.push(new Disco(color, i));
            colors.add(color);
        }
    }

    private String generarColor() {
        StringBuilder colorTemp = new StringBuilder("#");
        Random Temp = new Random();
        while (true) {
            colorTemp.append(Integer.toHexString(Temp.nextInt(256)));
            colorTemp.append(Integer.toHexString(Temp.nextInt(256)));
            colorTemp.append(Integer.toHexString(Temp.nextInt(256)));
            if (!colors.contains(colorTemp.toString())) {
                break;
            }
        }
        return colorTemp.toString();
    }
}
