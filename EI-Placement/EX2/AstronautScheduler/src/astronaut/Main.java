package astronaut;

public class Main {
    public static void main(String[] args) {
        ScheduleManager manager = ScheduleManager.getInstance();

        // Add observers
        manager.addObserver(new ConflictNotifier("Mission Control"));
        manager.addObserver(new Astronaut("John"));
        manager.addObserver(new Astronaut("Emma"));

        // Use Factory to create tasks
        Task t1 = TaskFactory.createTask("Morning Exercise", TaskType.EXERCISE, "08:00");
        Task t2 = TaskFactory.createTask("Space Research", TaskType.RESEARCH, "10:00");
        Task t3 = TaskFactory.createTask("System Maintenance", TaskType.MAINTENANCE, "10:00"); // conflict

        // Add tasks
        manager.addTask(t1);
        manager.addTask(t2);
        manager.addTask(t3);

        // Print schedule
        manager.showSchedule();
    }
}
