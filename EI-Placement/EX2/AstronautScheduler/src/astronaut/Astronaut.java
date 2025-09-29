package astronaut;

public class Astronaut implements Observer {
    private String astronautName;
    public Astronaut(String astronautName) { this.astronautName = astronautName; }

    public void update(String message) {
        System.out.println("Astronaut " + astronautName + " received: " + message);
    }
}
