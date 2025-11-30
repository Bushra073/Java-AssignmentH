package Result;

public class Student {
    private String name;
    private int[] marks;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return marks;
    }

    // Method to calculate average
    public double calculateAverage() throws InvalidScoreException {
        if (marks == null || marks.length == 0) {
            return 0; // Avoid division by zero
        }

        int sum = 0;
        for (int mark : marks) {
            if (mark < 0 || mark > 100) {
                throw new InvalidScoreException("Invalid score " + mark + ". Must be 0–100.");
            }
            sum += mark;
        }

        return sum / (double) marks.length;
    }
}
