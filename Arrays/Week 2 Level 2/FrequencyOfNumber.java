import java.util.Scanner;
public class FrequencyOfNumber {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the number from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		// Initialize the temp variable with number
		int temp = number;
		int count = 0;
		// Using while loop to find the count of digits
		while (temp != 0) {
			count++;
			temp /= 10;
		}
		// Initialize the digit array with len count
		int[] digit = new int[count];
		for (int i = count - 1; i >= 0; i--) {
			digit[i] = number % 10; // increments last digit
			number /= 10; // removes the last digits
		} // Initialize frequency array with len 10
		int[] frequency = new int[10];
		for(int i = 0; i < count; i++) {
			 frequency[digit[i]]++; 
		} // Displaying the results
		for (int i = 0; i < frequency.length; i++) {
			System.out.println("Digit " + i + ": " + frequency[i]);
		}
	}
}