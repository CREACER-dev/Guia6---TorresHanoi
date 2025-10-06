package BackEnd;

import java.awt.Color;
import common.size;

public class Disco {

    private int id;
    private Color color;
    private String estado;

    public Disco(String color, int id) {
        this.color = Color.decode(color);
        this.id = id;
        this.estado = "mouseExited";
    }

    public int getId() {
        return id;
    }
    
    public Color getColor() {
        return color;
    }

    public String getState() {
        return estado;
    }
    
    public void setState(String estado) {
        this.estado = estado;
    }
}
