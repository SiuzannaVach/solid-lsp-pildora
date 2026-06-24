package bad.shapes;

public class Main {
    static void testArea(Rectangle r) {
        r.setWidth(5);
        r.setHeight(4);
        int area = r.getArea();
        System.out.println("Area calculada: " + area);
        System.out.println("Area esperada:  20");
        if (area == 20) System.out.println("✅ TEST PASSED");
        else            System.out.println("❌ TEST FAILED → LSP violado!");
    }
    public static void main(String[] args) {
        System.out.println("=== Con Rectangle ===");
        testArea(new Rectangle());
        System.out.println("\n=== Con Square ===");
        testArea(new Square());
    }
}
