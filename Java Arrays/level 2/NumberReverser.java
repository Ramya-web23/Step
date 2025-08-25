import java.util.Scanner;

public class NumberReverser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        // Handle negative numbers
        boolean isNegative = number < 0;
        number = Math.abs(number);
        
        // Count the number of digits
        int temp = number;
        int digitCount = 0;
        while (temp != 0) {
            temp /= 10;
            digitCount++;
        }
        
        // Special case for 0
        if (digitCount == 0) {
            digitCount = 1;
        }
        
        // Create array to store digits
        int[] digits = new int[digitCount];
        
        // Extract digits and store in array
        for (int i = 0; i < digitCount; i++) {
            digits[i] = number % 10;
            number /= 10;
        }
        
        // Display the reversed number
        System.out.print("Reversed number: ");
        if (isNegative) {
            System.out.print("-");
        }
        for (int digit : digits) {
            System.out.print(digit);
        }
        
        scanner.close();
    }
}