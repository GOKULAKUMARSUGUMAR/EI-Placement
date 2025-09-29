package astronaut;

import java.util.*;

public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks = new ArrayList<>();
    private List<Observer> observers = new ArrayList<>();

    private ScheduleManager() {}

    public static ScheduleManager getInstance() {
        if (instance == null) instance = new ScheduleManager();
        return instance;
    }

    public void addObserver(Observer o) { observers.add(o); }

    public void addTask(Task task) {
        for (Task t : tasks) {
            if (t.getTime().equals(task.getTime())) {
                notifyObservers("Conflict detected! " + task + " clashes with " + t);
                return;
            }
        }
        tasks.add(task);
        notifyObservers("Task added: " + task);
    }

    private void notifyObservers(String message) {
        for (Observer o : observers) o.update(message);
    }

    public void showSchedule() {
        System.out.println("\n--- Astronaut Schedule ---");
        for (Task t : tasks) System.out.println(t);
    }
}
