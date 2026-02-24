import java.util.Scanner;
public class FizzBuzzArray {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get input from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		// Initialize fizzBuzzResult array with len of number
		String[] fizzBuzzResult = new String[number];
		// Initialize index with 0
		int index = 0;
		// Using for loop
		for (int i = 1; i <= number; i++) {
			// Checks if i is divisble by 3 and 5
			if ((i % 3 == 0) && (i % 5 == 0)) {
				fizzBuzzResult[index++] = "FizzBuzz";
			// Checks if i is divisble by 3
			} else if (i % 3 == 0) {
				fizzBuzzResult[index++] = "Fizz";
			// Checks if i is divisble by 5
			} else if (i % 5 == 0) {
				fizzBuzzResult[index++] = "Buzz";
			} else fizzBuzzResult[index++] = " " + i;
		} // Displaying the results
		for (int i = 0; i < index; i++) {
			System.out.println("Position (" + (i+1) + ") : " + fizzBuzzResult[i]);
		}
	}
}