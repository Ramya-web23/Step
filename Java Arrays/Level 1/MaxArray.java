import java.util.Scanner;

public class MaxArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numbers = new double[10]; // Array to store up to 10 numbers
        double total = 0.0;
        int index = 0;

        System.out.println("Enter up to 10 positive numbers. Enter 0 or a negative number to stop.");

        while (true) {
            System.out.print("Enter number " + (index + 1) + ": ");
            double userInput = scanner.nextDouble();

            // Break if input is 0 or negative
            if (userInput <= 0) {
                System.out.println("Stopping as you entered a non-positive number.");
                break;
            }

            // Break if array is full (10 numbers)
            if (index >= 10) {
                System.out.println("Stopping as you've reached the maximum of 10 numbers.");
                break;
            }

            // Store the number and increment index
            numbers[index] = userInput;
            index++;
        }

        // Display all entered numbers and compute the total
        System.out.println("\nNumbers entered:");
        for (int i = 0; i < index; i++) {
            System.out.println("Number " + (i + 1) + ": " + numbers[i]);
            total += numbers[i];
        }

        // Display the total sum
        System.out.println("\nThe sum of all numbers is: " + total);

        scanner.close(); // Close the scanner to prevent resource leaks
    }
}