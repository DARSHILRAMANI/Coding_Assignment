// public enum PriorityLevel {
//     HIGH, MEDIUM, LOW;

//     public static PriorityLevel fromString(String text) {
//         try {
//             return PriorityLevel.valueOf(text.toUpperCase());
//         } catch (IllegalArgumentException e) {
//             throw new IllegalArgumentException("Invalid priority. Use HIGH, MEDIUM or LOW");
//         }
//     }
// }
public enum PriorityLevel {
    HIGH("High"),
    MEDIUM("Medium"),
    LOW("Low");

    private final String displayName;

    PriorityLevel(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static PriorityLevel fromString(String text) {
        for (PriorityLevel level : PriorityLevel.values()) {
            if (level.displayName.equalsIgnoreCase(text)) {
                return level;
            }
        }
        throw new IllegalArgumentException("Invalid priority level: " + text);
    }
}