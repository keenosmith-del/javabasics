import java.util.Scanner;

public class MultipleElements {
    public static void main(String[] args) {

        int[][] numbers = new int[3][4];
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter 4 numbers:");

        for (int i = 0; i < 4; i++) {
            numbers[0][i] = scanner.nextInt();
        }

        for (int i = 0; i < 4; i++) {
            numbers[1][i] = numbers[0][i] * 2;
            numbers[2][i] = numbers[0][i] * 3;
        }

        System.out.println("\nResulting array:");

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 4; col++) {
                System.out.print(numbers[row][col] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}