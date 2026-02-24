import java.util.Scanner;
public class GradingSystem2DArray {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the number of students from the userr
		System.out.print("Enter the number of students : ");
		int numberOfStudents = input.nextInt();
		// Initialize a 2d array marks 
		double[][] marks = new double[numberOfStudents][3];
		// Initialize the array percentage 
		double[] percentage = new double[numberOfStudents];
		// Initialize the array grade 
		String[] grade = new String[numberOfStudents];
		// Using for loop
		for (int i = 0; i < numberOfStudents; i++) {
			// By index
			//columns( 0 = physics , 1 = chemistry & 2 = maths )
			// Get the ibnput from the user accordingly
			System.out.println("Student " + (i+1) + " : ");
			System.out.print("Enter the physics marks : ");
			marks[i][0] = input.nextDouble();
			System.out.print("Enter the chemistry marks : ");
			marks[i][1] = input.nextDouble();
			System.out.print("Enter the maths marks : ");
			marks[i][2] = input.nextDouble();
			System.out.println();
			// If the marks are negative decrement i and get input again
			if ((marks[i][0] < 0.0) || (marks[i][1] < 0.0) || (marks[i][2] < 0.0)) {
				System.out.println("Marks cannot be negative");
				System.out.println();
				i--;
				continue;
			} // Calculate percentage and store it in the array
			percentage[i] = ((marks[i][0] + marks[i][1] + marks[i][2]) / 3.0);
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
			System.out.println("Physics Marks : " + marks[i][0] );
			System.out.println("Chemistry Marks : " + marks[i][1] );
			System.out.println("Maths Marks : " + marks[i][2] );
			System.out.println("Percentage : " + percentage[i]);
			System.out.println("Grade : " + grade[i]);
			System.out.println();
		}
	}
}