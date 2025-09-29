package exercise1.structural;

import java.util.*;

interface Component {
    void showPrice();
}

class Leaf implements Component {
    private String name; private int price;
    public Leaf(String name, int price){ this.name=name; this.price=price; }
    public void showPrice(){ System.out.println(name + ": " + price); }
}

class Composite implements Component {
    private String name; private List<Component> children = new ArrayList<>();
    public Composite(String name){ this.name=name; }
    public void add(Component c){ children.add(c); }
    public void showPrice(){
        System.out.println(name + " contains:");
        for(Component c : children) c.showPrice();
    }
}

class CompositeDemo {
    public static void runDemo(){
        Leaf leaf1 = new Leaf("Item1",100);
        Leaf leaf2 = new Leaf("Item2",200);
        Composite comp = new Composite("Box1");
        comp.add(leaf1); comp.add(leaf2);
        comp.showPrice();
    }
}
