import java.util.Scanner;

public class MeanHeightCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] heights = new double[11]; // Array to store heights of 11 players
        double sum = 0.0;

        System.out.println("Enter the heights (in meters) of 11 football players:");

        // Input heights from the user
        for (int i = 0; i < 11; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = scanner.nextDouble();
            sum += heights[i]; // Add each height to the sum
        }

        // Calculate mean height
        double mean = sum / 11;

        // Display the mean height
        System.out.printf("\nThe mean height of the football team is: %.2f meters\n", mean);

        scanner.close();
    }
}