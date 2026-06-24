package good.shapes;

// ✅ VERSIÓN CORRECTA - Solo implementa Shape
public class Square implements Shape {
    private int side;

    public void setSide(int s) { this.side = s; }
    public int getSide() { return side; }
    @Override public double getArea() { return (double) side * side; }
}
