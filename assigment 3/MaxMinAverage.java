import java.util.Scanner;

public class MaxMinAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer (0 to stop): ");
        int number = input.nextInt();

        if (number == 0) {
            System.out.println("No numbers were entered.");
        } else {
            int max = number;
            int min = number;
            int sum = 0;
            int count = 0;

            while (number != 0) {
                if (number > max) {
                    max = number;
                }
                if (number < min) {
                    min = number;
                }
                sum += number;
                count++;

                System.out.print("Enter a positive integer (0 to stop): ");
                number = input.nextInt();
            }

            System.out.println("Largest number: " + max);
            System.out.println("Smallest number: " + min);
            System.out.println("Average: " + (double) sum / count);
        }

        input.close();
    }
}
