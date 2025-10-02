// import java.time.LocalTime;
// import java.time.format.DateTimeParseException;

// public class TaskFactory {

//     public Task createTask(String description, String startTime, String endTime, String priority) {
//         try {
//             LocalTime start = LocalTime.parse(startTime);
//             LocalTime end = LocalTime.parse(endTime);

//             if (!end.isAfter(start)) {
//                 throw new IllegalArgumentException("End time must be after start time");
//             }

//             PriorityLevel priorityLevel = PriorityLevel.fromString(priority);

//             return new Task(description, start, end, priorityLevel);

//         } catch (DateTimeParseException e) {
//             throw new IllegalArgumentException("Invalid time format. Use HH:mm (e.g., 09:00)");
//         }
//     }
// }
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class TaskFactory {

    public Task createTask(String description, String startTime, String endTime, String priority) {
        try {
            LocalTime start = LocalTime.parse(startTime);
            LocalTime end = LocalTime.parse(endTime);

            if (!end.isAfter(start)) {
                throw new IllegalArgumentException("End time must be after start time");
            }

            PriorityLevel priorityLevel = PriorityLevel.fromString(priority);

            return new Task(description, start, end, priorityLevel);

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid time format");
        }
    }
}