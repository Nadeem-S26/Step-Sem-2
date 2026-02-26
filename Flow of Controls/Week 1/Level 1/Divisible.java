import java.util.Scanner;
public class Divisible {
      public static void main (String[] args) {
		Scanner input = new Scanner (System.in); // Create a input object
		System.out.print("Enter a number : "); // Get number from the user
		int number = input.nextInt();
		input.close(); // Close the input object
		boolean result;
		 // Check if the number is divisible by 5
		if ( number % 5 == 0 ) {
			result = true ;
		} else {
			result = false ;
		}
		System.out.println("Is the number " + number + " divisible by 5? " + result );
	}
}