package FrontEnd;

import PilaEnlazada.Pila;
import BackEnd.Disco;
import common.size;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import javax.swing.JPanel;

public class PilaFront extends JPanel {

    private int discosDeJuego;
    private Pila pila;

    public PilaFront(ArrayList<String> colorsDiscos, int discosDeJuego, Pila pila) {
        this.pila = pila;
        this.discosDeJuego = discosDeJuego;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(Color.BLACK);
        g2d.fillRoundRect((size.getWidth() / 2) - 10, 0, 20, size.getHeight() + 5, 10, 10);

        // Dibujando los discos
        int widthPanel = size.getWidth();
        int heightPanel = size.getHeight();
        Pila copy = new Pila<>(pila);
        
        for (int i = copy.size(); i >= 1; i--) {
            Disco disco = (Disco) copy.pop();
            g2d.setColor(disco.getColor());
            int posX = (((disco.getId() - 1) * (widthPanel / (discosDeJuego > 3 ? 5 : 3))) / 2);
            int posY = (heightPanel - ((heightPanel / (discosDeJuego + (heightPanel > 150 ? 2 : 1))) * i));
            int width = (widthPanel - ((disco.getId() - 1) * (widthPanel / (discosDeJuego > 3 ? 5 : 3))));
            int height = ((heightPanel) / (discosDeJuego + (heightPanel > 150 ? 2 : 1)));
            switch(disco.getState()) {
                case "mouseEntered" -> {
                    g2d.setColor(Color.DARK_GRAY);
                    g2d.fillRect(posX - 5, posY - 10, width + 10, height + 10);
                    g2d.setColor(disco.getColor());
                    g2d.fillRect(posX, posY - 5, width, height);
                }
                case "mouseExited" -> {
                    g2d.fillRect(posX, posY, width, height);
                }
                case "mouseClicked" -> {
                    g2d.setColor(Color.DARK_GRAY);
                    g2d.fillRect(posX - 5, posY - 15, width + 10, height + 10);
                    g2d.setColor(disco.getColor());
                    g2d.fillRect(posX, posY - 10, width, height);
                }
                default -> {
                    g2d.fillRect(posX, posY, width, height);
                }
            }
        }
    }
}
