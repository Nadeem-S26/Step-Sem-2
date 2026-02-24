import java.util.Scanner;
public class GradingSystemArray {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get ht enumber of students from the user
		System.out.print("Enter the number of students : ");
		int numberOfStudents = input.nextInt();
		// Initialize the arrays needed for storing marks
		double[] physics = new double[numberOfStudents];
		double[] chemistry = new double[numberOfStudents];
		double[] maths = new double[numberOfStudents];
		// Initialize array to store percentage
		double[] percentage = new double[numberOfStudents];
		// Initialize array to store the grade
		String[] grade = new String[numberOfStudents];
		// Using for loop
		for (int i = 0; i < numberOfStudents; i++) {
			// Get physics ,chemistry and maths marks from the user
			System.out.println("Student " + (i+1) + " : ");
			System.out.print("Enter the physics marks : ");
			physics[i] = input.nextDouble();
			System.out.print("Enter the chemistry marks : ");
			chemistry[i] = input.nextDouble();
			System.out.print("Enter the maths marks : ");
			maths[i] = input.nextDouble();
			System.out.println();
			// If the marks are negative decrement i and get input again
			if ((physics[i] < 0.0) || (chemistry[i] < 0.0) || (maths[i] < 0.0)) {
				System.out.println("Marks cannot be negative");
				System.out.println();
				i--;
				continue;
			} // Calculate percentage and store in the array
			percentage[i] = ((physics[i] + chemistry[i] + maths[i]) / 3.0);
			// Using percentage find grade and store the respective grade
			if (percentage[i] >= 80) {
				grade[i] = "A";
			} else if (percentage[i] >= 70 && percentage[i] < 80) {
				grade[i] = "B";
			} else if (percentage[i] >= 60 && percentage[i] < 70) {
				grade[i] = "C";
			} else if (percentage[i] >= 50 && percentage[i] < 60) {
				grade[i] = "D";
			} else if (percentage[i] >= 40 && percentage[i] < 50) {
				grade[i] = "E";
			} else {
				grade[i]= "R";
			}
		} // Displaying the results
		for (int i = 0; i < numberOfStudents; i++) {
			System.out.println("Student " + (i+1) + " : ");
			System.out.println("Physics Marks : " + physics[i] );
			System.out.println("Chemistry Marks : " + chemistry[i] );
			System.out.println("Maths Marks : " + maths[i] );
			System.out.println("Percentage : " + percentage[i]);
			System.out.println("Grade : " + grade[i]);
			System.out.println();
		}
	}
}