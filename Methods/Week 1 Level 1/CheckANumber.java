import java.util.Scanner;
public class CheckANumber {
	public static int checkTypeOfInteger(int number) {
	// Check the number a return value respectively
		if (number > 0) return 1;
		else if (number < 0) return -1;
		else return 0;
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// Get input from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		input.close();
		// Calling the method
		System.out.println("0 - Zero ,1 - Positive,(-1) - Negative");
		System.out.println("The Number "+ number + " is " + checkTypeOfInteger(number));
	}
}