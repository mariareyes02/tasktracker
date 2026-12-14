<<<<<<< HEAD
import java.util.ArrayList;

public class Main {

    public static void addTask(String taskName) {
        addTask(taskName, "normal");
    }

    public static void addTask(String taskName, String priority) {
        Task.tasks.add(new Task(taskName, priority));
        System.out.println("Added task: " + taskName +
                " (priority: " + priority + ")");
    }

    public static void listTasks() {
        ArrayList<Task> sorted = new ArrayList<>(Task.tasks);
        sorted.sort((a, b) -> Boolean.compare(a.done(), b.done()));
        for (int i = 0; i < sorted.size(); i++) {
            Task t = sorted.get(i);
            String status = t.done() ? "x" : " ";
            System.out.println((i + 1) + ". [" + status + "] " + t.getName());
        }
    }

    public static void main(String[] args) {
        String task1 = "Buy milk";
        String task2 = "Walk the dog";
        boolean task1Removed = false;
        boolean task2Removed = true;

        System.out.println("My Tasks:");
        /*
         * System.out.println("1. " + task1);
         * System.out.println("2. " + task2);
         */

        if (!task1Removed) {
            System.out.println("1. " + task1);
        }
        if (!task2Removed) {
            System.out.println("2. " + task2);
        }
    }
}
=======
public class Main {
    public static void main(String[] args) {
        String task1 = "Buy milk";
        String task2 = "Walk the dog";

        boolean task1Removed = false;
        boolean task2Removed = false;

        boolean task1Done = true;
        boolean task2Done = false;

        String status1 = "[ ]";
        if (task1Done) {
            status1 = "[x]";
        }

        String status2 = "[ ]";
        if (task2Done) {
            status2 = "[x]";
        }

        System.out.println("My Tasks:");

        for (int i = 0; i < 20; i++) {
            System.out.print("-");
        }
        System.out.println();

        if (!task1Removed) {
            System.out.println("1. " + status1 + " " + task1);
        }

        if (!task2Removed) {
            System.out.println("2. " + status2 + " " + task2);
        }
    }
}
>>>>>>> 16a35bab78b5590e64294dec0194666018abe527
