import java.util.Scanner;
import java.util.Arrays;

public class FactorFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            scanner.close();
            return;
        }

        int maxFactor = 10; // Initial array size
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) { // Check if i is a factor
                if (index == maxFactor) { // Array is full
                    // Double the array size
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];
                    // Copy existing factors to new array
                    System.arraycopy(factors, 0, temp, 0, factors.length);
                    factors = temp;
                }
                factors[index++] = i; // Store the factor
            }
        }

        // Trim the array to actual size
        int[] result = Arrays.copyOf(factors, index);

        // Display factors
        System.out.print("Factors of " + number + ": ");
        for (int factor : result) {
            System.out.print(factor + " ");
        }

        scanner.close();
    }
}