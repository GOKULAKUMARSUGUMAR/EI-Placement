package exercise1.behavioral;

import java.util.*;

public class Subject {
    private List<Observer> observers = new ArrayList<>();
    public void attach(Observer o) { observers.add(o); }
    public void notifyObservers(String msg) {
        for(Observer o : observers) o.update(msg);
    }
}
