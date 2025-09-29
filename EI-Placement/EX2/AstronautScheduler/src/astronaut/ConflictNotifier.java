package astronaut;

public class ConflictNotifier implements Observer {
    private String name;
    public ConflictNotifier(String name) { this.name = name; }

    public void update(String message) {
        System.out.println("[" + name + "] ALERT: " + message);
    }
}
