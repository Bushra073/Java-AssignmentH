package Result;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int[] marks = new int[3];
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter mark for subject " + (i + 1) + ": ");
                marks[i] = Integer.parseInt(sc.nextLine());
            }

            Student student = new Student(name, marks);
            double average = student.calculateAverage();

            System.out.println("\n--- Student Result ---");
            System.out.println("Name: " + student.getName());
            int[] studentMarks = student.getMarks();
            for (int i = 0; i < studentMarks.length; i++) {
                System.out.println("Subject " + (i + 1) + ": " + studentMarks[i]);
            }
            System.out.println("Average: " + average);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numbers.");
        } catch (InvalidScoreException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e);
        } finally {
            sc.close();
        }
    }
}
