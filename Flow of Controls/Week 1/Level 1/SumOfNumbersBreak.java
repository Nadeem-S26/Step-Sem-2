import java.util.Scanner;
public class SumOfNumbersBreak {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		double total = 0.0;
		while (true) {
			System.out.print("Enter the value to sum : ");
			double number = input.nextDouble();
			if (number <= 0) break;
			else total += number;
		}
		System.out.print("The Sum of Numbers until Zero or negative value is : " + total);
	}

}
