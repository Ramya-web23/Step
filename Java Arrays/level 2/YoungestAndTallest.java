import java.util.Scanner;

public class YoungestAndTallest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String[] friends = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];
        
        // Input ages and heights
        for (int i = 0; i < 3; i++) {
            System.out.printf("Enter %s's age: ", friends[i]);
            ages[i] = scanner.nextInt();
            
            System.out.printf("Enter %s's height (in cm): ", friends[i]);
            heights[i] = scanner.nextDouble();
        }
        
        // Find youngest
        int minAge = ages[0];
        String youngest = friends[0];
        
        for (int i = 1; i < 3; i++) {
            if (ages[i] < minAge) {
                minAge = ages[i];
                youngest = friends[i];
            }
        }
        
        // Find tallest
        double maxHeight = heights[0];
        String tallest = friends[0];
        
        for (int i = 1; i < 3; i++) {
            if (heights[i] > maxHeight) {
                maxHeight = heights[i];
                tallest = friends[i];
            }
        }
        
        // Display results
        System.out.println("\nResults:");
        System.out.println("Youngest friend: " + youngest + " (Age: " + minAge + ")");
        System.out.println("Tallest friend: " + tallest + " (Height: " + maxHeight + " cm)");
        
        scanner.close();
    }
}