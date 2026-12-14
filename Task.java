import java.util.ArrayList;

public class Task {

    static ArrayList<Task> tasks = new ArrayList<>();

    private final String name;
    private final String priority;
    private boolean isDone;

    public Task(boolean isDone) {
        this("Task", "normal", isDone);
    }

    public Task(String name, String priority) {
        this(name, priority, false);
    }

    private Task(String name, String priority, boolean isDone) {
        this.name = name;
        this.priority = priority;
        this.isDone = isDone;
    }

    public boolean done() {
        return isDone;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        tasks.add(new Task(false));
        tasks.add(new Task(true));

        countTasks();
    }

    public static void countTasks() {
        int total = tasks.size();
        int done = 0;

        for (Task task : tasks) {
            if (task.done()) {
                done++;
            }
        }

        System.out.println(done + "/" + total + " tasks complete");
    }
}