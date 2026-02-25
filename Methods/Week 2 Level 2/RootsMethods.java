import java.util.Scanner;
public class RootsMethods{
    // Method to find the roots of a quadratic equation
    public static double[] findRoots(double a, double b, double c) {
        double delta = Math.pow(b, 2) - (4 * a * c); 
        if (delta > 0) {
            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2 * a);
            return new double[]{root1, root2};
        }
        else if (delta == 0) {
            double root = -b / (2 * a);
            return new double[]{root};
        }
        else {
            return new double[]{}; 
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the coefficients a, b, and c for the equation ax^2 + bx + c:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        if (a == 0) {
            System.out.println("This is not a quadratic equation. Coefficient 'a' must not be zero.");
            return;
        }
        double[] roots = findRoots(a, b, c);
        if (roots.length == 2) {
            System.out.println("The equation has two roots: " + roots[0] + " and " + roots[1]);
        } else if (roots.length == 1) {
            System.out.println("The equation has one root: " + roots[0]);
        } else {
            System.out.println("The equation has no real roots.");
        }

        sc.close();
    }
}