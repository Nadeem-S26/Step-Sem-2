import java.util.Scanner;
public class CountOfDigits {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Gte input from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		input.close();
		int originalNumber = number;
		// Initialize count variable
		int count = 0;
		while (number != 0) {
			count += 1;
			number = number / 10;
		}
		System.out.println("Number of Digits in number " + originalNumber + " is " + count);
	}
}