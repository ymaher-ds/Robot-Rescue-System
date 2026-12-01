public class Task {

    private String description;
    private String location;
    private int priority;

    public Task(String description, String location, int priority) {

        this.description = description;
        this.location = location;
        this.priority = priority;
    }

    // Getters:
    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        String taskState = "Task: " + this.description + ", " + this.location + ", " + this.priority;
        return super.toString();
    }
}
