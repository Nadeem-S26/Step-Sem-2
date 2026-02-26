import java.util.Scanner;
public class NaturalNumberSum {
	public static void main (String[] args ){
		Scanner input = new Scanner (System.in); // Create a input object
		System.out.print("Enter a natural number : "); //Get a natural number from the user
		int number = input.nextInt();
		input.close(); // Close the input object
		// Check if the number is natural or not
		if (number >= 0){ 
			// Using this formula find the sum of natural numbers
			int sum = number * (number + 1) /2; 
			System.out.println("The sum of " + number + " natural numbers is " + sum );
		} else {
			System.out.println("The number " + number + " is not a natural number " );
		}
	}
}	
		