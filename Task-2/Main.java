// import java.util.List;
// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         ScheduleManager manager = ScheduleManager.getInstance();
//         TaskFactory factory = new TaskFactory();
//         Scanner scanner = new Scanner(System.in);

//         System.out.println("=== Astronaut Schedule Manager ===");

//         while (true) {
//             System.out.println("\n1. Add Task");
//             System.out.println("2. Remove Task");
//             System.out.println("3. View Tasks");
//             System.out.println("4. Exit");
//             System.out.print("Choose option: ");

//             String choice = scanner.nextLine();

//             switch (choice) {
//                 case "1":
//                     addTask(manager, factory, scanner);
//                     break;
//                 case "2":
//                     removeTask(manager, scanner);
//                     break;
//                 case "3":
//                     viewTasks(manager);
//                     break;
//                 case "4":
//                     System.out.println("Goodbye!");
//                     scanner.close();
//                     return;
//                 default:
//                     System.out.println("Invalid choice!");
//             }
//         }
//     }

//     private static void addTask(ScheduleManager manager, TaskFactory factory, Scanner scanner) {
//         try {
//             System.out.print("Enter description: ");
//             String desc = scanner.nextLine();

//             System.out.print("Enter start time (HH:mm): ");
//             String start = scanner.nextLine();

//             System.out.print("Enter end time (HH:mm): ");
//             String end = scanner.nextLine();

//             System.out.print("Enter priority (HIGH/MEDIUM/LOW): ");
//             String priority = scanner.nextLine();

//             Task task = factory.createTask(desc, start, end, priority);
//             manager.addTask(task);
//             System.out.println("Task added successfully!");

//         } catch (Exception e) {
//             System.out.println("Error: " + e.getMessage());
//         }
//     }

//     private static void removeTask(ScheduleManager manager, Scanner scanner) {
//         System.out.print("Enter task description to remove: ");
//         String desc = scanner.nextLine();

//         if (manager.removeTask(desc)) {
//             System.out.println("Task removed successfully!");
//         } else {
//             System.out.println("Task not found!");
//         }
//     }

//     private static void viewTasks(ScheduleManager manager) {
//         List<Task> tasks = manager.getAllTasks();

//         if (tasks.isEmpty()) {
//             System.out.println("No tasks scheduled.");
//         } else {
//             System.out.println("\n--- Scheduled Tasks ---");
//             for (int i = 0; i < tasks.size(); i++) {
//                 System.out.println((i + 1) + ". " + tasks.get(i));
//             }
//         }
//     }
// }
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ScheduleManager manager = ScheduleManager.getInstance();
        TaskFactory factory = new TaskFactory();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Astronaut Schedule Manager ===");

        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addTask(manager, factory, scanner);
                    break;
                case "2":
                    removeTask(manager, scanner);
                    break;
                case "3":
                    viewTasks(manager);
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addTask(ScheduleManager manager, TaskFactory factory, Scanner scanner) {
        try {
            System.out.print("Enter description: ");
            String desc = scanner.nextLine();

            System.out.print("Enter start time (HH:mm): ");
            String start = scanner.nextLine();

            System.out.print("Enter end time (HH:mm): ");
            String end = scanner.nextLine();

            System.out.print("Enter priority (High/Medium/Low): ");
            String priority = scanner.nextLine();

            Task task = factory.createTask(desc, start, end, priority);
            manager.addTask(task);
            System.out.println("Task added successfully. No conflicts.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeTask(ScheduleManager manager, Scanner scanner) {
        System.out.print("Enter task description to remove: ");
        String desc = scanner.nextLine();

        if (manager.removeTask(desc)) {
            System.out.println("Task removed successfully.");
        } else {
            System.out.println("Error: Task not found.");
        }
    }

    private static void viewTasks(ScheduleManager manager) {
        List<Task> tasks = manager.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
        } else {
            char label = 'a';
            for (Task task : tasks) {
                System.out.println(label + ". " + task);
                label++;
            }
        }
    }
}