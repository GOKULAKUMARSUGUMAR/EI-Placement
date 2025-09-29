package exercise1.behavioral;

public class ObserverPatternDemo {
    public static void runDemo() {
        Subject subject = new Subject();
        Observer obs1 = message -> System.out.println("Observer 1 received: " + message);
        Observer obs2 = message -> System.out.println("Observer 2 received: " + message);
        subject.attach(obs1);
        subject.attach(obs2);

        subject.notifyObservers("Task added: Morning Exercise");
    }
}
