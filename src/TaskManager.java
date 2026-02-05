import java.util.*;

public class TaskManager {

    private ArrayList<String> tasksArray;
    private LinkedList<String> tasksLinked;

    public TaskManager() {
        tasksArray = new ArrayList<>();
        tasksLinked = new LinkedList<>();
    }

    // Add task
    public void addTask(String task) {

        if (task == null || task.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid task! Task cannot be empty.");
        }

        tasksArray.add(task);
        tasksLinked.add(task);

        System.out.println("Task added: " + task);
    }

    // Sort tasks
    public void sortTasks() {
        Collections.sort(tasksArray);
        Collections.sort(tasksLinked);

        System.out.println("Tasks sorted successfully.");
    }

    // Search task
    public int searchTask(String task) {

        int index = tasksArray.indexOf(task);

        if (index == -1) {
            System.out.println("Task not found: " + task);
        } else {
            System.out.println("Task found at index: " + index);
        }

        return index;
    }

    // Remove task
    public boolean removeTask(String task) {

        boolean removed1 = tasksArray.remove(task);
        boolean removed2 = tasksLinked.remove(task);

        if (removed1 && removed2) {
            System.out.println("Task removed: " + task);
            return true;
        } else {
            System.out.println("Task not found. Cannot remove.");
            return false;
        }
    }

    // Find longest task
    public String getLongestTask() {

        if (tasksArray.isEmpty()) {
            return "No tasks available.";
        }

        String longest = tasksArray.get(0);

        for (String task : tasksArray) {

            if (task.length() > longest.length()) {
                longest = task;
            }
        }

        return longest;
    }

    public String getTaskByIndex(int index) {

        try {

            return tasksArray.get(index);

        } catch (IndexOutOfBoundsException e) {

            System.out.println("Error: Invalid index! " + e.getMessage());
            return null;

        } finally {

            System.out.println("Index access attempted.");

        }
    }

    // Display all tasks
    public void displayTasks() {

        System.out.println("\nTasks (ArrayList): " + tasksArray);
        System.out.println("Tasks (LinkedList): " + tasksLinked);

    }
}
