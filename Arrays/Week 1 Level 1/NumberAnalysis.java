import java.util.Scanner;
public class NumberAnalysis{
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Array numbers is initialized
		int[] numbers = new int[5];
		// Get input from the user and store it in numbers array
		System.out.println("Enter 5 numbers : ");
		for (int i = 0; i < numbers.length; i++) {
			numbers[i] = input.nextInt();
		}
		for (int i = 0; i < numbers.length; i++) {
			// Check if the number is postive
			if(numbers[i] > 0) {
				// Check if the number is even
				if (numbers[i] % 2 == 0) {
					System.out.println(numbers[i] + " is even");
				// Check if the number is odd
				} else {
					System.out.println(numbers[i] + " is odd");
				}
			// Check if the number is negative
			} else if (numbers[i] < 0) {
				System.out.println(numbers[i] + " is negative");
			} else {
				System.out.println("Zero");
			}
		}
		// Check if the first and last elemant are equal, greater or lesser
		// Display the results
		if (numbers[0] == numbers[numbers.length - 1]) {
			System.out.println("First element and Last element are equal");
		} else if (numbers[0] > numbers[numbers.length - 1]) {
			System.out.println("First element is greater than Last element");
		} else {
			System.out.println("Last element is greater than First element");
		}
	}
}