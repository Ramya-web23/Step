import java.util.Scanner;

public class DigitFrequencyCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        long number = Math.abs(scanner.nextLong()); // Handle negative numbers
        
        // Count number of digits
        int digitCount = 0;
        long temp = number;
        while (temp != 0) {
            temp /= 10;
            digitCount++;
        }
        
        // Special case for 0
        if (digitCount == 0) {
            digitCount = 1;
        }
        
        // Store digits in array
        int[] digits = new int[digitCount];
        temp = number;
        for (int i = digitCount - 1; i >= 0; i--) {
            digits[i] = (int)(temp % 10);
            temp /= 10;
        }
        
        // Count frequency of each digit (0-9)
        int[] frequency = new int[10];
        for (int digit : digits) {
            frequency[digit]++;
        }
        
        // Display results
        System.out.println("\nDigit Frequency in " + number + ":");
        System.out.println("Digit\tFrequency");
        
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + "\t" + frequency[i]);
            }
        }
        
        scanner.close();
    }
}