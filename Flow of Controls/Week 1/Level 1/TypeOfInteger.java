import java.util.Scanner;
public class TypeOfInteger {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		if (number > 0) {
			System.out.print("Positive");
		} else if (number < 0) {
			System.out.print("Negative");
		} else {
			System.out.print("Zero");
		}
	}
}