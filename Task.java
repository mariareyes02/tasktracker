import java.util.ArrayList;

public class Task {

    static ArrayList<Task> tasks = new ArrayList<>();

    private boolean isDone;

    public Task(boolean isDone) {
        this.isDone = isDone;
    }

    public boolean done() {
        return isDone;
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