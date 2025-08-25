import java.util.Scanner;

public class WindChillCalculator {

    // Method to calculate wind chill temperature
    public static double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature + 
               (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get temperature and wind speed input from user
        System.out.print("Enter the temperature in Fahrenheit: ");
        double temperature = scanner.nextDouble();

        System.out.print("Enter the wind speed in mph: ");
        double windSpeed = scanner.nextDouble();

        // Wind chill formula is valid only for wind speed > 3 mph and temp <= 50°F
        if (windSpeed < 3 || temperature > 50) {
            System.out.println("Note: Wind chill formula is valid only for temp ≤ 50°F and wind speed ≥ 3 mph.");
        }

        // Calculate and print wind chill
        double windChill = calculateWindChill(temperature, windSpeed);
        System.out.printf("The wind chill temperature is: %.2f°F\n", windChill);

        scanner.close();
    }
}
