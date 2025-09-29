package astronaut;

public class TaskFactory {
    public static Task createTask(String name, TaskType type, String time) {
        return new Task(name, type, time);
    }
}
