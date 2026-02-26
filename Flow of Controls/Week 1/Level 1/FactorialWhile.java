import java.util.Scanner;
public class FactorialWhile {
	public static void main (String[] args ){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a  positive integer : ");
		int number = input.nextInt();
		input.close();
		int originalNumber = number;
		int factorial = 1;
		if (number >= 1) {	
			while (number >= 1) {
			factorial *= number;
			number --;
			}
			System.out.print("The factorial of the number " + originalNumber + " is " + factorial);
		} else {
			System.out.print("The number " + number + " is not a  positive integer");
		}
	}	
}