import java.util.Scanner;

public class BMICalculator2D {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of persons: ");
        int numPersons = scanner.nextInt();
        
        // 2D array to store height (index 0), weight (index 1), and BMI (index 2)
        double[][] personData = new double[numPersons][3];
        String[] weightStatus = new String[numPersons];
        
        // Input data for each person
        for (int i = 0; i < numPersons; i++) {
            System.out.printf("\nPerson %d:\n", i + 1);
            
            // Input height with validation
            while (true) {
                System.out.print("Enter height in meters: ");
                personData[i][0] = scanner.nextDouble();
                if (personData[i][0] > 0) break;
                System.out.println("Height must be positive. Please try again.");
            }
            
            // Input weight with validation
            while (true) {
                System.out.print("Enter weight in kilograms: ");
                personData[i][1] = scanner.nextDouble();
                if (personData[i][1] > 0) break;
                System.out.println("Weight must be positive. Please try again.");
            }
            
            // Calculate BMI
            personData[i][2] = personData[i][1] / (personData[i][0] * personData[i][0]);
            
            // Determine weight status
            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }
        
        // Display results
        System.out.println("\nBMI Results:");
        System.out.printf("%-10s %-10s %-10s %-10s %-15s\n", 
                         "Person", "Height(m)", "Weight(kg)", "BMI", "Status");
        
        for (int i = 0; i < numPersons; i++) {
            System.out.printf("%-10d %-10.2f %-10.2f %-10.2f %-15s\n",
                            i + 1, personData[i][0], personData[i][1], 
                            personData[i][2], weightStatus[i]);
        }
        
        scanner.close();
    }
}