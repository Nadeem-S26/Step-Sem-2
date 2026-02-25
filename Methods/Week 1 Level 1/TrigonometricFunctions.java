import java.util.Scanner;
public class TrigonometricFunctions {
	public static double[] calculateTrigonometricFunctions(double angle){
		// Convert angle to radians
		double radians = Math.toRadians(angle);
		// Find sin, cos & tan;
		double sin = Math.sin(radians);
		double cos = Math.cos(radians);
		double tan = Math.tan(radians);
		// return results in array
		return new double[]{sin,cos,tan};
	}
	public static void main (String[] args) {
		Scanner input = new Scanner(System.in);
		// Get input from the user
		System.out.print("Enter the angle : ");
		double angle = input.nextDouble();
		// Store the result in an array
		double[] results = calculateTrigonometricFunctions(angle);
		System.out.println("Sine : " + results[0]);
		System.out.println("Cosine : " + results[1]);
		System.out.println("Tangent : " + results[2]);
	}
}