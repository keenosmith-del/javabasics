import java.util.ArrayList;
import java.util.Scanner;

public class LongWords {
    public static void main(String[] args) {

        ArrayList<String> words = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter words (0 to stop):");

        while (true) {
            String input = scanner.nextLine();

            if (input.equals("0")) {
                break;
            }

            words.add(input);
        }

        int count = 0;

        for (String word : words) {
            if (word.length() > 4) {
                count++;
            }
        }

        int totalLength = 0;

        for (String word : words) {
            totalLength += word.length();
        }

        double average = 0;

        if (words.size() > 0) {
            average = (double) totalLength / words.size();
        }

        System.out.println("Words with more than four letters: " + count);
        System.out.println("Average length of words: " + average);

        scanner.close();
    }
}