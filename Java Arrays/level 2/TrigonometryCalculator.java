import java.util.Scanner;

public class TrigonometryCalculator {

    // Method to calculate sine, cosine, and tangent
    public static double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle); // Convert degrees to radians
        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);
        return new double[] { sine, cosine, tangent };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get angle input from user
        System.out.print("Enter an angle in degrees: ");
        double angle = scanner.nextDouble();

        // Call method to get trig values
        double[] result = calculateTrigonometricFunctions(angle);

        // Display results
        System.out.printf("Sine(%.2f°) = %.4f\n", angle, result[0]);
        System.out.printf("Cosine(%.2f°) = %.4f\n", angle, result[1]);
        System.out.printf("Tangent(%.2f°) = %.4f\n", angle, result[2]);

        scanner.close();
    }
}
