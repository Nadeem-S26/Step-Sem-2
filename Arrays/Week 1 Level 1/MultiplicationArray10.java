import java.util.Scanner;
public class MultiplicationArray10{
	public static void main (String[] args) {
		Scanner input = new Scanner(System.in);
		// initialize the array multiplication with length 10
		int[] multiplicationResult = new int[10];
		// Get input from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		// To assign the values for the respective index
		for (int i = 0 ; i <= (multiplicationResult.length - 1); i++) {
			multiplicationResult[i] = number * (i+1);
		}
		// Displaying the output
		for (int i = 0; i <= (multiplicationResult.length - 1); i++) {
			System.out.println(number + " * " + (i + 1) + " = " + multiplicationResult[i]);
		}
	}
}