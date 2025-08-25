import java.util.Scanner;

public class MatrixToArrayConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get matrix dimensions from user
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();
        
        // Create and populate the 2D array
        int[][] matrix = new int[rows][cols];
        System.out.println("Enter matrix elements:");
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("Enter element [%d][%d]: ", i, j);
                matrix[i][j] = scanner.nextInt();
            }
        }
        
        // Create 1D array and copy elements
        int[] flatArray = new int[rows * cols];
        int index = 0;
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                flatArray[index++] = matrix[i][j];
            }
        }
        
        // Display results
        System.out.println("\nOriginal 2D Matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        System.out.println("\nFlattened 1D Array:");
        for (int num : flatArray) {
            System.out.print(num + " ");
        }
        
        scanner.close();
    }
}