package software.ulpgc.katas;

public record Student(String name, double firstExam, double secondExam) {
    public double average() {
        return (firstExam + secondExam) / 2;
    }
}
