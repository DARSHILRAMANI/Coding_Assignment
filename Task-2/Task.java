// import java.time.LocalTime;

// public class Task {
//     private String description;
//     private LocalTime startTime;
//     private LocalTime endTime;
//     private PriorityLevel priority;

//     public Task(String description, LocalTime startTime, LocalTime endTime, PriorityLevel priority) {
//         this.description = description;
//         this.startTime = startTime;
//         this.endTime = endTime;
//         this.priority = priority;
//     }

//     public String getDescription() {
//         return description;
//     }

//     public LocalTime getStartTime() {
//         return startTime;
//     }

//     public LocalTime getEndTime() {
//         return endTime;
//     }

//     public PriorityLevel getPriority() {
//         return priority;
//     }

//     public boolean conflictsWith(Task other) {
//         return this.startTime.isBefore(other.endTime) &&
//                 other.startTime.isBefore(this.endTime);
//     }

//     @Override
//     public String toString() {
//         return String.format("%s - %s: %s [%s]",
//                 startTime, endTime, description, priority);
//     }
// }
import java.time.LocalTime;

public class Task {
    private String description;
    private LocalTime startTime;
    private LocalTime endTime;
    private PriorityLevel priority;

    public Task(String description, LocalTime startTime, LocalTime endTime, PriorityLevel priority) {
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public PriorityLevel getPriority() {
        return priority;
    }

    public boolean conflictsWith(Task other) {
        return this.startTime.isBefore(other.endTime) &&
                other.startTime.isBefore(this.endTime);
    }

    @Override
    public String toString() {
        return String.format("%s - %s: %s [%s]",
                startTime, endTime, description, priority.getDisplayName());
    }
}