import java.util.Scanner;
public class BMI2DArray {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the total number of persons
		System.out.print("Enter the total no of persons : ");
		int totalPersons = input.nextInt();
		// Initialize the array personData[2D Array] & weightStatus
		double[][] personData = new double[totalPersons][3];
        String[] weightStatus = new String[totalPersons];
		for (int i = 0; i < totalPersons; i++){
			System.out.println("Person " + (i+1) + " : ");
			// Get the height from the user
			System.out.print("Enter height (in cms) : ");
			double heightCms= input.nextDouble();
			// Convert the height from cms to m
			double heightMeters = heightCms/100.0;
			personData[i][0] = heightMeters;
			// Get the weight from the user
			System.out.print("Enter weight (in kgs) : ");
			personData[i][1]= input.nextDouble();
			System.out.println();
			// If the value is negative make user re-enter the values
			if (personData[i][0] <= 0 || personData[i][1] <= 0) {
				System.out.println("Height/Weight must be positive. Please try again.");
				System.out.println();
				i--;
				continue;
			} // Calculate BMI
			personData[i][2] = personData[i][1] / (personData[i][0] * personData[i][0]);
			// Using conditional statements
			// To assign respective status to status array
			if (personData[i][2] <= 18.4) {
				weightStatus[i] = "Underweight";
			} else if (personData[i][2] >= 18.5 && personData[i][2] <= 24.9) {
				weightStatus[i] = "Normal";
			} else if (personData[i][2] >= 25.0 && personData[i][2] <= 39.9) {
				weightStatus[i] = "Overweight";
			} else {
				weightStatus[i] = "Obese";
			}
		} // Displaying the results
		for (int i = 0; i < totalPersons; i++) {
			System.out.println("Person " + (i+1) + " : ");
			System.out.println("Height : " + personData[i][0] + "m");
			System.out.println("Weight : " + personData[i][1] + "kg");
			System.out.println("BMI : " + personData[i][2]);
			System.out.println("Status : " + weightStatus[i]);
			System.out.println();
		}
	}
}			