import java.util.Scanner;

public class bmi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get user input
        
        double weight = 80;
        double height = 1.8;
        
        // Calculate BMI
        double bmi = calculateBMI(weight, height);
        
        // Display results
        System.out.printf("\nYour BMI is: %.2f\n", bmi);
        System.out.println("Category: " + getBMICategory(bmi));
        
        scanner.close();
    }
    
    // Method to calculate BMI
    private static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }
    
    // Method to determine BMI category
    private static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal weight";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}