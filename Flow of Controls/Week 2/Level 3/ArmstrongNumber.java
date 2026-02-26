import java.util.Scanner;
public class ArmstrongNumber {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		input.close();
		// Intialize sum variable
		int sum = 0;
		int originalNumber = number;
		// Loop till the number is not equal to zero
		while (number != 0) {
			int lastDigit = number % 10;
			sum += (lastDigit * lastDigit * lastDigit);
			number = number / 10;

		}
		// Check if the number is equal to original number
		if (originalNumber == sum) {
			System.out.println(originalNumber + " is an Armstring Number");
		} else {
			System.out.print(originalNumber + " is not an Armstrong Number");
		}
	}
}
		
		