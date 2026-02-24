import java.util.Scanner;
public class ReverseArray {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the number from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		// initializ1e the variable count,index,temp
		int count = 0, index = 0,temp = number;
		// Using while loop find the count of digits
		while (temp != 0) {
			count++; // Increment count
			temp /= 10;
		}
		// Initialize the digits array with len count
		int[] digits = new int[count];
		// Using while loop add the number one by one
		while (number != 0) {
			// last digit of the number is added
			digits[index++] = number % 10;
			number /= 10;
		}
		// Displaying the reversed number
		System.out.print("The reversed number is : ");
		for (int i = 0; i < count; i++) {
			System.out.print(digits[i]);
		}
		System.out.println();
	}
}