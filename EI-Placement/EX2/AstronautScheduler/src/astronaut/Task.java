package astronaut;

public class Task {
    private String name;
    private TaskType type;
    private String time;

    public Task(String name, TaskType type, String time) {
        this.name = name;
        this.type = type;
        this.time = time;
    }

    public String getName() { return name; }
    public TaskType getType() { return type; }
    public String getTime() { return time; }

    @Override
    public String toString() {
        return name + " (" + type + ") at " + time;
    }
}
