import java.util.Scanner;
public class SwitchCaseCalculator{
	public static void main(String[] args){
		Scanner input = new Scanner (System.in);
		// Get the first & second number from the user
		System.out.print("Enter First Operand : ");
		double first = input.nextDouble();
		System.out.print("Enter Second Operand : ");
		double second = input.nextDouble();
		// Get the operator from th user
		System.out.print("Enter Operation to perform(+,-,*,/) : ");
		String op = input.next();
		input.close();
		// Using switch case
		switch (op) {
			case "+" :
				System.out.println("Addition : " + (first + second));
				break;
			case "-" :
				System.out.println("Subtraction : " + (first - second));
				break;
			case "*" :
				System.out.println("Multiplication : " + (first * second));
				break;
			case "/" :
				System.out.println("Division : " + (first / second));
				break;
			default :
				System.out.println("Invalid Operator");
		}
	}
}