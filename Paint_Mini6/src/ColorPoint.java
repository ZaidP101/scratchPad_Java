import java.awt.*;

public class ColorPoint {
    private Color color;
    private int x;
    private int y;

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public Color getColor() {
        return color;
    }

    public ColorPoint(int x, int y, Color color){
        this.x = x;
        this.y= y;
        this.color = color;
    }
}
