package BackEnd;

import common.*;
import PilaEnlazada.Pila;
import javax.swing.JPanel;
import java.util.Random;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.Timer;

public class Juego {

    private int discosDeJuego;
    private Pila<Disco> pilaA;
    private Pila<Disco> pilaB;
    private Pila<Disco> pilaC;
    private ArrayList<String> colors;
    private int movimientos;
    private Timer timer;
    private JPanel jPanel1;

    public Juego(JPanel jPanel1) {
        this.jPanel1 = jPanel1;
        while (true) {
            discosDeJuego = solicitar.datoInteger(jPanel1, "Ingrese la cantidad de discos", "Ingrese cantidad");
            if (discosDeJuego == Integer.MIN_VALUE) {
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

    public ArrayList<String> getColors() {
        return colors;
    }

    public int getDiscosDeJuego() {
        return discosDeJuego;
    }

    public void mover(Pila origen, Pila destino, JLabel jLabel) {
        if (validarMovimiento(origen, destino)) {
            destino.push(origen.pop());
            movimientos++;
            jLabel.setText("");
            validarVictoria(jLabel);
        } else {
            jLabel.setText("Movimiento no válido");
        }
    }

    private boolean validarMovimiento(Pila origen, Pila destino) {
        try {
            int idDestino = ((Disco) destino.peek()).getId();
            int idOrigen = ((Disco) origen.peek()).getId();
            return (idDestino < idOrigen);
        } catch (RuntimeException ex) {
            return true;
        }
    }

    public int getMovimientos() {
        return movimientos;
    }

    public void validarVictoria(JLabel jLabel) {
        if (pilaC.size() == discosDeJuego) {
            timer.stop();
            jLabel.setText("Congratulations!!!");
            solicitar.datoOption(jPanel1, "El programa se cerrará", new String[] {"Aceptar"});
            System.exit(0);
        }
    }

    private void inicializarJuego() {
        colors = new ArrayList<>();
        movimientos = 0;
        pilaA = new Pila();
        pilaB = new Pila();
        pilaC = new Pila();
        for (int i = 1; i <= discosDeJuego; i++) {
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

    public void resetJLabelFooter(JLabel jLabel) {
        timer = new Timer(3000, e -> {
            if (!jLabel.getText().isEmpty()) {
                jLabel.setText("");
            }
        });
        timer.start();
    }
}
