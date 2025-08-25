import java.util.Scanner;
import java.util.Arrays;

public class DynamicDigitAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        long number = Math.abs(scanner.nextLong()); // Handle negative numbers and large inputs
        
        int maxDigits = 10;
        int[] digits = new int[maxDigits];
        int index = 0;
        
        // Store digits with dynamic array expansion
        while (number != 0) {
            if (index == maxDigits) {
                // Expand array size by 10
                maxDigits += 10;
                int[] temp = new int[maxDigits];
                System.arraycopy(digits, 0, temp, 0, digits.length);
                digits = temp;
            }
            digits[index++] = (int)(number % 10);
            number /= 10;
        }
        
        // Find largest and second largest digits
        int largest = -1;
        int secondLargest = -1;
        
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        
        // Display results
        System.out.print("Digits in the number: ");
        for (int i = index - 1; i >= 0; i--) {
            System.out.print(digits[i] + " ");
        }
        
        System.out.println("\nLargest digit: " + largest);
        if (secondLargest != -1) {
            System.out.println("Second largest digit: " + secondLargest);
        } else {
            System.out.println("All digits are the same (" + largest + ")");
        }
        
        scanner.close();
    }
}