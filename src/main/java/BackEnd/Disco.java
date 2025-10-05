package BackEnd;

import java.awt.Color;

public class Disco {

    private Color color;
    private int id;

    public Disco(String color, int id) {
        this.color = Color.decode(color);
        this.id = id;
    }

    public Color getColor() {
        return color;
    }

    public int getId() {
        return id;
    }
}
