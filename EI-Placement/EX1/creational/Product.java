package exercise1.creational;

abstract class Product {
    abstract void use();
}

class ProductA extends Product { void use() { System.out.println("Using Product A"); } }
class ProductB extends Product { void use() { System.out.println("Using Product B"); } }
