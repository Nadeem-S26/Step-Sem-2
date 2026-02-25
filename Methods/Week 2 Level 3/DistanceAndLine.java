import java.util.Scanner;

public class DistanceAndLine {
    
    // Method to calculate the Euclidean distance between two points
    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }

    // Method to calculate the slope and y-intercept of the line
    public static double[] calculateLineEquation(double x1, double y1, double x2, double y2) {
        double[] lineEquation = new double[2]; // lineEquation[0] = slope (m), lineEquation[1] = y-intercept (b)
        
        // Calculate slope (m)
        double slope = (y2 - y1) / (x2 - x1);
        
        // Calculate y-intercept (b)
        double yIntercept = y1 - (slope * x1);
        
        lineEquation[0] = slope;
        lineEquation[1] = yIntercept;
        return lineEquation;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take inputs for two points
        System.out.print("Enter x1: ");
        double x1 = scanner.nextDouble();
        System.out.print("Enter y1: ");
        double y1 = scanner.nextDouble();
        System.out.print("Enter x2: ");
        double x2 = scanner.nextDouble();
        System.out.print("Enter y2: ");
        double y2 = scanner.nextDouble();

        // Calculate the Euclidean distance
        double distance = calculateDistance(x1, y1, x2, y2);
        System.out.printf("The Euclidean distance between the two points is: %.2f%n", distance);

        // Calculate the equation of the line
        double[] lineEquation = calculateLineEquation(x1, y1, x2, y2);
        System.out.printf("The equation of the line is: y = %.2fx + %.2f%n", lineEquation[0], lineEquation[1]);

        scanner.close();
    }
}
