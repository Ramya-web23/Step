import java.util.Scanner;

public class LargestDigitsFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        final int MAX_DIGITS = 10;
        int[] digits = new int[MAX_DIGITS];
        int index = 0;
        
        // Store digits in array
        while (number != 0 && index < MAX_DIGITS) {
            digits[index++] = number % 10;  // Get last digit
            number /= 10;                  // Remove last digit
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
        System.out.println("Second largest digit: " + 
                          (secondLargest != -1 ? secondLargest : "None (all digits were equal)"));
        
        scanner.close();
    }
}