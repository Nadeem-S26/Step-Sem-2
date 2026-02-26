import java.util.Scanner;
public class HarshadNumber{
	public static void main(String[] args){
		Scanner input = new Scanner (System.in);
		// Get the number from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		input.close();
		int originalNumber = number;
		// Initialize sum variable
		int sum = 0;
		// Loop till number is not equal to zero
		while (number != 0) {
			// Get the last digit of the number ansd sum it
			int lastDigit = number % 10;
			sum += lastDigit;
			// To remove the last digit 
			number = number /10;
		}
		// Check if the number is divisible by sum
		if (originalNumber % sum == 0) {
			System.out.println(originalNumber + " is a Harshad Number");
		} else {
			System.out.print(originalNumber + " is not a Harshad Number");
		}
	}
}	
			