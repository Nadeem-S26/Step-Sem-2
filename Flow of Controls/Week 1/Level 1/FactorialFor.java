import java.util.Scanner;
public class FactorialFor {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a  positive integer : ");
		int number = input.nextInt();
		input.close();
		int factorial = 1;
		if (number >= 1) {	
			for (int i = 1 ; i <= number ; i++) {
			factorial *= i;
			}
			System.out.print("The factorial of the number " + number + " is " + factorial);
		} else {
			System.out.print("The number " + number + " is not a  positive integer");
		}
	}	
}	