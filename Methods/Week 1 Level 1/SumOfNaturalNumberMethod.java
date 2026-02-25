import java.util.Scanner;
public class SumOfNaturalNumberMethod {
	public static int findSum(int number) {
		// Initialize sum variable
		int sum = 0;
		// Check if the number is natural
		if (number > 0) {
			// Using for loop calculating sum of natural number
			for (int  i = 1; i <= number; i++) {
				sum += i;
			}
		} else System.out.println("The number is not a natural number");
		return sum; // return the value to the main function
	}
	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		// Get input from the user
		System.out.print("Enter an Integer : ");
		int number = input.nextInt();
		input.close();
		// Calling the method
		System.out.println("The sum of natural number "+ number + " is " + findSum(number));
	}
}