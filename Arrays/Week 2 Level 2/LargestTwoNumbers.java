import java.util.Scanner;
public class LargestTwoNumbers {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the input from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		int maxDigits = 10;
		// Initialize the digits array
		int[] digits = new int[maxDigits];
		// Initialize variable index
		int index = 0;
		// Using while loop
		while (number != 0){
			// to break loop if the index and maxDigits is equal
			if (index == maxDigits) break;
			int lastDigit = number % 10 ;
			// adding the last digit into the aarray
			digits[index++] = lastDigit;
			number = number / 10;
		}
		// Initalize the variable firstMax and secondMax
		int firstMax = 0;
		int secondMax  = 0;
		// Using looop find the first largest and second largest
		for (int i = 0; i < index; i++) {
			if (digits[i] > firstMax) {
				firstMax = digits[i];
			} else if ((digits[i] > secondMax) && (digits[i] != firstMax)) {
				secondMax = digits[i];
			}
		} // Displaying the results
		System.out.println("First Largest number is " + firstMax);
		System.out.println("Second Largest number is " + secondMax);
	}
}