// import java.util.*;

// public class ScheduleManager {
//     private static ScheduleManager instance;
//     private List<Task> tasks;

//     private ScheduleManager() {
//         tasks = new ArrayList<>();
//     }

//     public static ScheduleManager getInstance() {
//         if (instance == null) {
//             instance = new ScheduleManager();
//         }
//         return instance;
//     }

//     public void addTask(Task newTask) {
//         for (Task task : tasks) {
//             if (task.conflictsWith(newTask)) {
//                 throw new IllegalArgumentException("Task conflicts with: " + task.getDescription());
//             }
//         }
//         tasks.add(newTask);
//     }

//     public boolean removeTask(String description) {
//         for (Task task : tasks) {
//             if (task.getDescription().equals(description)) {
//                 tasks.remove(task);
//                 return true;
//             }
//         }
//         return false;
//     }

//     public List<Task> getAllTasks() {
//         tasks.sort((t1, t2) -> t1.getStartTime().compareTo(t2.getStartTime()));
//         return new ArrayList<>(tasks);
//     }

//     public void clearTasks() {
//         tasks.clear();
//     }
// }
import java.util.*;

public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks;

    private ScheduleManager() {
        tasks = new ArrayList<>();
    }

    public static ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }

    public void addTask(Task newTask) {
        for (Task task : tasks) {
            if (task.conflictsWith(newTask)) {
                throw new IllegalArgumentException(
                        "Task conflicts with existing task \"" + task.getDescription() + "\"");
            }
        }
        tasks.add(newTask);
    }

    public boolean removeTask(String description) {
        for (Task task : tasks) {
            if (task.getDescription().equals(description)) {
                tasks.remove(task);
                return true;
            }
        }
        return false;
    }

    public List<Task> getAllTasks() {
        tasks.sort((t1, t2) -> t1.getStartTime().compareTo(t2.getStartTime()));
        return new ArrayList<>(tasks);
    }

    public boolean hasTasks() {
        return !tasks.isEmpty();
    }
}