import java.util.Scanner;
public class MultiplicationArray{
	public static void main (String[] args) {
		Scanner input = new Scanner(System.in);
		// initialize the array multiplication with length 4
		int[] multiplication = new int[4];
		// Get input from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		// To assign the values for the respective index
		for (int i = 0 ; i <= (multiplication.length - 1); i++) {
			multiplication[i] = number * (i + 6);
		}
		// Displaying the output
		for (int i = 0; i <= (multiplication.length - 1); i++) {
			System.out.println(number + " * " + (i + 6) + " = " + multiplication[i]);
		}
	}
}