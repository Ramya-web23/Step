import java.util.Scanner;

public class ZaraBonusCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int EMPLOYEE_COUNT = 10;
        
        double[] salaries = new double[EMPLOYEE_COUNT];
        int[] yearsOfService = new int[EMPLOYEE_COUNT];
        double[] bonuses = new double[EMPLOYEE_COUNT];
        double[] newSalaries = new double[EMPLOYEE_COUNT];
        
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        System.out.println("Enter details for 10 employees:");
        
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            while (true) {
                System.out.printf("\nEmployee %d:\n", i + 1);
                System.out.print("Enter current salary: ");
                double salary = scanner.nextDouble();
                System.out.print("Enter years of service: ");
                int years = scanner.nextInt();
                
                if (salary > 0 && years >= 0) {
                    salaries[i] = salary;
                    yearsOfService[i] = years;
                    break;
                }
                System.out.println("Invalid input! Values must be positive.");
            }
        }
        
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            double bonusRate = yearsOfService[i] > 5 ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * bonusRate;
            newSalaries[i] = salaries[i] + bonuses[i];
            
            totalOldSalary += salaries[i];
            totalBonus += bonuses[i];
            totalNewSalary += newSalaries[i];
        }
        
        System.out.println("\nEmployee Bonus Details:");
        System.out.printf("%10s %12s %8s %12s %12s\n", 
                         "Employee", "Old Salary", "Years", "Bonus", "New Salary");
        
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            System.out.printf("%10d $%11.2f %8d $%11.2f $%11.2f\n",
                            i + 1, salaries[i], yearsOfService[i], bonuses[i], newSalaries[i]);
        }
        
        System.out.println("\nSummary for Zara:");
        System.out.println("Total Bonus Payout: $" + String.format("%.2f", totalBonus));
        System.out.println("Total Old Salary: $" + String.format("%.2f", totalOldSalary));
        System.out.println("Total New Salary: $" + String.format("%.2f", totalNewSalary));
        
        scanner.close();
    }
}