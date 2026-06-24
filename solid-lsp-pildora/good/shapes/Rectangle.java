package good.shapes;

// ✅ VERSIÓN CORRECTA
public class Rectangle implements Shape, Resizable {
    private int width;
    private int height;

    @Override public void setWidth(int width)   { this.width = width; }
    @Override public void setHeight(int height) { this.height = height; }
    public int getWidth()  { return width; }
    public int getHeight() { return height; }
    @Override public double getArea() { return width * height; }
}
