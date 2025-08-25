import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of persons: ");
        int numPersons = scanner.nextInt();
        
        // Arrays to store data
        double[] heights = new double[numPersons];
        double[] weights = new double[numPersons];
        double[] bmis = new double[numPersons];
        String[] statuses = new String[numPersons];
        
        // Input data for each person
        for (int i = 0; i < numPersons; i++) {
            System.out.printf("\nPerson %d:\n", i + 1);
            System.out.print("Enter height in meters: ");
            heights[i] = scanner.nextDouble();
            System.out.print("Enter weight in kilograms: ");
            weights[i] = scanner.nextDouble();
            
            // Calculate BMI
            bmis[i] = weights[i] / (heights[i] * heights[i]);
            
            // Determine weight status
            if (bmis[i] <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmis[i] <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmis[i] <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        
        // Display results
        System.out.println("\nBMI Results:");
        System.out.printf("%-10s %-10s %-10s %-10s %-15s\n", 
                         "Person", "Height(m)", "Weight(kg)", "BMI", "Status");
        
        for (int i = 0; i < numPersons; i++) {
            System.out.printf("%-10d %-10.2f %-10.2f %-10.2f %-15s\n",
                            i + 1, heights[i], weights[i], bmis[i], statuses[i]);
        }
        
        scanner.close();
    }
}