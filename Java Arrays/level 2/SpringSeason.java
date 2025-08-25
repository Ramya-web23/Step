import java.util.Scanner;

public class public class SpringSeason {

    // Method to check if the date falls in Spring season
    public static boolean isSpringSeason(int month, int day) {
        if ((month == 3 && day >= 20) || 
            (month == 4
 {

    // Method to check number type
    public static int checkNumber(int number) {
        if (number > 0) {
            return 1; // Positive
        } else if (number < 0) {
            return -1; // Negative
        } else {
            return 0; // Zero
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter an integer: ");
        int inputNumber = scanner.nextInt();

        // Call method and store result
        int result = checkNumber(inputNumber);

        // Display the result
        if (result == 1) {
            System.out.println("The number is Positive.");
        } else if (result == -1) {
            System.out.println("The number is Negative.");
        } else {
            System.out.println("The number is Zero.");
        }

        scanner.close();
    }
}
