package good.shapes;

public class Main {
    static void printArea(Shape s, String name) {
        System.out.println(name + " → Area: " + s.getArea());
    }
    public static void main(String[] args) {
        System.out.println("=== LSP Cumplido ✅ ===\n");
        Rectangle rect = new Rectangle();
        rect.setWidth(5); rect.setHeight(4);
        printArea(rect, "Rectangle (5x4)");

        Square sq = new Square();
        sq.setSide(4);
        printArea(sq, "Square (lado 4)");

        System.out.println("\nAmbos funcionan como Shape sin sorpresas 🎉");
    }
}
