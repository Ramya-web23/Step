import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        
        // Arrays to store data
        int[][] marks = new int[numStudents][3]; // [physics, chemistry, maths]
        double[] percentages = new double[numStudents];
        char[] grades = new char[numStudents];
        
        // Input marks for each student
        for (int i = 0; i < numStudents; i++) {
            System.out.printf("\nStudent %d:\n", i + 1);
            
            // Input Physics marks with validation
            while (true) {
                System.out.print("Enter Physics marks (out of 100): ");
                marks[i][0] = scanner.nextInt();
                if (marks[i][0] >= 0 && marks[i][0] <= 100) break;
                System.out.println("Marks must be between 0-100. Please try again.");
            }
            
            // Input Chemistry marks with validation
            while (true) {
                System.out.print("Enter Chemistry marks (out of 100): ");
                marks[i][1] = scanner.nextInt();
                if (marks[i][1] >= 0 && marks[i][1] <= 100) break;
                System.out.println("Marks must be between 0-100. Please try again.");
            }
            
            // Input Maths marks with validation
            while (true) {
                System.out.print("Enter Maths marks (out of 100): ");
                marks[i][2] = scanner.nextInt();
                if (marks[i][2] >= 0 && marks[i][2] <= 100) break;
                System.out.println("Marks must be between 0-100. Please try again.");
            }
            
            // Calculate percentage
            percentages[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            
            // Determine grade
            if (percentages[i] >= 80) {
                grades[i] = 'A';
            } else if (percentages[i] >= 70) {
                grades[i] = 'B';
            } else if (percentages[i] >= 60) {
                grades[i] = 'C';
            } else if (percentages[i] >= 50) {
                grades[i] = 'D';
            } else if (percentages[i] >= 40) {
                grades[i] = 'E';
            } else {
                grades[i] = 'R';
            }
        }
        
        // Display results
        System.out.println("\nStudent Results:");
        System.out.printf("%-10s %-10s %-10s %-10s %-12s %-10s %-30s\n", 
                        "Student", "Physics", "Chemistry", "Maths", "Percentage", "Grade", "Remarks");
        
        for (int i = 0; i < numStudents; i++) {
            String remarks = "";
            switch (grades[i]) {
                case 'A': remarks = "Level 4, above agency-normalized standards"; break;
                case 'B': remarks = "Level 3, at agency-normalized standards"; break;
                case 'C': remarks = "Level 2, below, but approaching agency-normalized standards"; break;
                case 'D': remarks = "Level 1, well below agency-normalized standards"; break;
                case 'E': remarks = "Level 1-, too below agency-normalized standards"; break;
                case 'R': remarks = "Remedial standards"; break;
            }
            
            System.out.printf("%-10d %-10d %-10d %-10d %-12.2f %-10c %-30s\n",
                            i + 1, marks[i][0], marks[i][1], marks[i][2], 
                            percentages[i], grades[i], remarks);
        }
        
        scanner.close();
    }
}