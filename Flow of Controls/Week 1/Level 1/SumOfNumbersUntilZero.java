import java.util.Scanner;
public class SumOfNumbersUntilZero {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		double total = 0.0;
		System.out.print("Enter the first value : ");
		double number = input.nextDouble();
		while (number != 0) {
			total += number;
			System.out.print("Enter the next Value : ");
            number = input.nextDouble();
		}
		System.out.println("The Sum of numbers until the user enters 0 is : " + total);
	}
}		