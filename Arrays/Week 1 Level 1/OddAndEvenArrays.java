import java.util.Scanner;
public class OddAndEvenArrays {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the input from the user
		System.out.print("Enter the Limit : ");
		int number = input.nextInt();
		// Initialize arrays odd and even with len (number/2 + 1)
		int[] odd = new int[number/2 + 1];
		int[] even = new int [number/2 + 1];
		// Initialize index variables for the odd and even with 0
		int oddIndex = 0;
		int evenIndex = 0;
		// Check if the number is natural number
		if (number > 0) {
			// Loop rins from 1 to limit(number)
			for (int i = 1; i <= number ; i++) {
				// appends the value of i if odd in even array
				if (i % 2 != 0) odd[oddIndex++] = i;
				// appends the value of i if even in even array
				else even[evenIndex++] = i;
			} // Displaying the output for odd numbers
			System.out.print("Odd Numbers : ");
			for (int i = 0; i < oddIndex; i++) {
				System.out.print(odd[i] + " ");
			} // Displaying the output for even number
			System.out.print("\nEven Numbers : ");
			for (int i = 0; i < evenIndex; i++) {
				System.out.print(even[i] + " ");
			} // Error message if the number is not natural 
		} else {
			System.err.println("Invalid number");
		}
	}
}