import java.util.Scanner;
public class StudentAge {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// intialize the student age array with len 10
		int[] studentAge = new int[10]; 
		// Using for loop get the age for the 10 students
		for (int i = 0; i < studentAge.length; i++) {
			System.out.print("Enter Age of Student "+ (i + 1) + " : ");
			studentAge[i] = input.nextInt();
		}
		// Using for loop 
		for (int i = 0; i < studentAge.length; i++) {
			// if the age is given with negative
			if (studentAge[i] < 0) {
				System.out.println("Invalid Age");
			// Check if the stydent age greater tha 18 or not
			} else if (studentAge[i] >= 18) {
				System.out.println("The student with the age " + studentAge[i] + " can vote");
			} else {
				System.out.println("The student with the age " + studentAge[i] + " cannot vote");
			}
		}
	}
}