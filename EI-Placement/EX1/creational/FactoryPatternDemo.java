package exercise1.creational;

public class FactoryPatternDemo {
    public static void runDemo() {
        Product a = ProductFactory.createProduct("A");
        Product b = ProductFactory.createProduct("B");
        a.use(); b.use();
    }
}

class ProductFactory {
    public static Product createProduct(String type) {
        switch(type) {
            case "A": return new ProductA();
            case "B": return new ProductB();
            default: return null;
        }
    }
}
