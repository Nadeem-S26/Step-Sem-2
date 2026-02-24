import java.util.Scanner;
public class MeanHeight {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Initialize the variable sum
		double sum = 0.0;
		// Initialize array heights with len 11
		double[] heights = new double[11];
		// Get user input for the 11 students and stores in array heights
		for (int i = 0; i < (heights.length); i++) {
			System.out.print("Enter the height of student " + (i + 1) + ": ");
			heights[i] = input.nextDouble();
		}
		// Finding the sum if the array heights
		for (int i = 0; i < (heights.length); i++) {
			sum += heights[i];
		}
		// Calculate the mean of the sum 
		double meanOfHeights = sum / 11;
		System.out.println("The mean height of the football team is " + meanOfHeights);
	}
}			