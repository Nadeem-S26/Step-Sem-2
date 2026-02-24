import java.util.Scanner;
public class LargestTwoNumbersTemp {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the input from the user
		System.out.print("Enter a number : ");
		long number = input.nextLong();
		int maxDigits = 10;
		// Initialize the digits array
		long[] digits = new long[maxDigits];
		// Initialize variable index
		int index = 0;
		//Using While Loop 
		while (number != 0) {
			// to break loop if the index and maxDigits is equal
			if (index == maxDigits) {
				maxDigits *= 2;
				long[] temp = new long[maxDigits];
				System.arraycopy(digits, 0, temp, 0, index);
				digits = temp;
			}
			// adding the last digit into the aarray
			digits[index++] = number % 10;
			number = number / 10;
		}
		// Initalize the variable firstMax and secondMax
		long firstMax = 0;
		long secondMax  = 0;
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