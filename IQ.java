import java.util.Scanner;

public class IQ {
    public static void main(String[] args) {

        int[] testResults = new int[5];
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter IQ score for person " + (i + 1) + ": ");
            testResults[i] = scanner.nextInt();
        }

        int sum = 0;

        for (int i = 0; i < 5; i++) {
            sum += testResults[i];
        }

        double average = sum / 5.0;

        String description;

        if (average >= 130) {
            description = "Very high";
        } else if (average >= 120) {
            description = "High";
        } else if (average >= 110) {
            description = "High average";
        } else if (average >= 90) {
            description = "Average";
        } else if (average >= 80) {
            description = "Low average";
        } else if (average >= 70) {
            description = "Borderline";
        } else {
            description = "Extremely low";
        }

        System.out.println("Average IQ: " + average);
        System.out.println("Description: " + description);

        scanner.close();
    }
}