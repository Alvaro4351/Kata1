package software.ulpgc.katas;

public record Task(String title, int estimatedHours, int doneHours) {
    public int remainingHours() {
        return estimatedHours - doneHours;
    }
}
