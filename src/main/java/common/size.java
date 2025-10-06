package common;

public class size {
    
    private static int width;
    private static int height;
    
    public static void setWidth(int width) {
        size.width = width;
    }
    
    public static void setHeight(int height) {
        size.height = height;
    }
    
    public static int getWidth() {
        return size.width;
    }
    
    public static int getHeight() {
        return size.height;
    }
}
