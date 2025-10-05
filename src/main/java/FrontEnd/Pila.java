package FrontEnd;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Pila extends JPanel{
    
    private int width;
    private int height;
    private int cantidadDiscos;
    private JLabel tittle;
    
    public Pila(JLabel tittle) {
        this.tittle = tittle;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        width = getWidth();
        height = getHeight();

        tittle.setText("Ancho: " + width + " | Alto: " + height);
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    }
}
