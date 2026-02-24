import java.util.Scanner;
public class BMIArray {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the total number of persons
		System.out.print("Enter the total no of persons : ");
		int totalPersons = input.nextInt();
		// Initailize the array height,weight,bmi,status 
		// with respective datatypes with len of totalPersons
		double[] height = new double[totalPersons];
		double[] weight = new double[totalPersons];
		double[] bmi = new double[totalPersons];
		String[] status = new String[totalPersons];
		// Using for loop
		for (int i = 0; i < totalPersons; i++){
			System.out.println("Person " + (i+1) + " : ");
			// Get the height from the user
			System.out.print("Enter height (in cms) : ");
			double heightCms= input.nextDouble();
			// Convert the height from cms to m
			double heightMeters = heightCms/100.0;
			height[i] = heightMeters;
			// Get the weight from the user
			System.out.print("Enter weight (in kgs) : ");
			weight[i] = input.nextDouble();
			System.out.println();
			// Calculate BMI
			bmi[i] = weight[i] / (height[i] * height[i]);
			// Using conditional statements
			// To assign respective status to status array
			if (bmi[i] <= 18.4) {
				status[i] = "Underweight";
			} else if (bmi[i] >= 18.5 && bmi[i] <= 24.9) {
				status[i] = "Normal";
			} else if (bmi[i] >= 25.0 && bmi[i] <= 39.9) {
				status[i] = "Overweight";
			} else {
				status[i] = "Obese";
			}
		} // Displaying the results
		for (int i = 0; i < totalPersons; i++) {
			System.out.println("Person " + (i+1) + " : ");
			System.out.println("Height : " + height[i] + "m");
			System.out.println("Weight : " + weight[i] + "kg");
			System.out.println("BMI : " + bmi[i]);
			System.out.println("Status : " + status[i]);
			System.out.println();
		}
	}
}			