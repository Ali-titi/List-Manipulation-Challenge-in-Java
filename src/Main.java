import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int choice;

        do {

            System.out.println("\nTASK MANAGER MENU");
            System.out.println("-----------------------------");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Sort Tasks");
            System.out.println("4. Search Task");
            System.out.println("5. Remove Task");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task: ");
                    String task = input.nextLine();

                    try {
                        manager.addTask(task);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    manager.displayTasks();
                    break;

                case 3:
                    manager.sortTasks();
                    break;

                case 4:
                    System.out.print("Enter task to search: ");
                    String search = input.nextLine();

                    manager.searchTask(search);
                    break;

                case 5:
                    System.out.print("Enter task to remove: ");
                    String remove = input.nextLine();

                    manager.removeTask(remove);
                    break;

                case 6:

                    System.out.println("Exiting program!!!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        input.close();
    }
}
