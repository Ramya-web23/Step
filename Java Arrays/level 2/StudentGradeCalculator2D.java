import java.util.Scanner;

public class StudentGradeCalculator2D {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();
        
        // 2D array to store marks [student][subject]
        // Index 0: Physics, 1: Chemistry, 2: Maths
        int[][] marks = new int[numStudents][3];
        double[] percentages = new double[numStudents];
        char[] grades = new char[numStudents];
        
        // Input marks for each student
        for (int i = 0; i < numStudents; i++) {
            System.out.printf("\nStudent %d:\n", i + 1);
            
            // Input marks for each subject with validation
            String[] subjects = {"Physics", "Chemistry", "Maths"};
            for (int j = 0; j < 3; j++) {
                while (true) {
                    System.out.printf("Enter %s marks (out of 100): ", subjects[j]);
                    marks[i][j] = scanner.nextInt();
                    if (marks[i][j] >= 0 && marks[i][j] <= 100) break;
                    System.out.println("Marks must be between 0-100. Please try again.");
                }
            }
            
            // Calculate percentage (average of 3 subjects)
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
            String remarks = getRemarks(grades[i]);
            System.out.printf("%-10d %-10d %-10d %-10d %-12.2f %-10c %-30s\n",
                            i + 1, marks[i][0], marks[i][1], marks[i][2], 
                            percentages[i], grades[i], remarks);
        }
        
        scanner.close();
    }
    
    private static String getRemarks(char grade) {
        switch (grade) {
            case 'A': return "Level 4, above agency-normalized standards";
            case 'B': return "Level 3, at agency-normalized standards";
            case 'C': return "Level 2, below, but approaching agency-normalized standards";
            case 'D': return "Level 1, well below agency-normalized standards";
            case 'E': return "Level 1-, too below agency-normalized standards";
            case 'R': return "Remedial standards";
            default: return "";
        }
    }
}