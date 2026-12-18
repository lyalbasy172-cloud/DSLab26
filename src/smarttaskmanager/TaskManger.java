package smarttaskmanager;
import java.util.Scanner;

public class TaskManger {
    private TaskLinkedList tasks = new TaskLinkedList();
    private Scanner input = new Scanner(System.in);

    public void start() {
        int choice;

        do {
            System.out.println("\n===== SMART TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. Display Tasks");
            System.out.println("3. Search Task");
            System.out.println("4. Update Task");
            System.out.println("5. Delete Task");
            System.out.println("6. Sort Tasks");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addTask();
                    break;

                case 2:
                    tasks.display();
                    break;

                case 3:
                    searchTask();
                    break;

                case 4:
                    updateTask();
                    break;

                case 5:
                    deleteTask();
                    break;

                case 6:
                    tasks.sortByPriority();
                    System.out.println("Tasks sorted successfully.");
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);
    }

    private void addTask() {
        System.out.print("Enter ID: ");
        int id = input.nextInt();
        input.nextLine();

        if (tasks.search(id) != null) {
            System.out.println("ID already exists.");
            return;
        }

        System.out.print("Enter Title: ");
        String title = input.nextLine();

        System.out.print("Enter Description: ");
        String description = input.nextLine();

        System.out.print("Priority (High/Medium/Low): ");
        String priority = input.nextLine();

        System.out.print("Status (Pending/Completed): ");
        String status = input.nextLine();

        Task task = new Task(id, title, description, priority, status);
        tasks.add(task);

        System.out.println("Task added successfully!");
    }

    private void searchTask() {
        System.out.print("Enter Task ID: ");
        int id = input.nextInt();
        input.nextLine();

        Task task = tasks.search(id);

        if (task == null) {
            System.out.println("Task not found.");
        } else {
            System.out.println(task);
        }
    }

    private void updateTask() {
        System.out.print("Enter Task ID: ");
        int id = input.nextInt();
        input.nextLine();

        if (tasks.search(id) == null) {
            System.out.println("Task not found.");
            return;
        }

        System.out.print("New Title: ");
        String title = input.nextLine();

        System.out.print("New Description: ");
        String description = input.nextLine();

        System.out.print("New Priority: ");
        String priority = input.nextLine();

        System.out.print("New Status: ");
        String status = input.nextLine();

        boolean result = tasks.update(id, title, description, priority, status);

        if (result) {
            System.out.println("Task updated successfully.");
        } else {
            System.out.println("Update failed.");
        }
    }

    private void deleteTask() {
        System.out.print("Enter Task ID: ");
        int id = input.nextInt();
        input.nextLine();

        boolean result = tasks.delete(id);

        if (result) {
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Task not found.");
        }}
}
