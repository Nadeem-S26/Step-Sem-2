import java.util.Scanner;
public class AbundantNumber{
	public static void main(String[] args){
		Scanner input = new Scanner (System.in);
		// Get the number from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		input.close();
		// Initialize sum variable
		int sum = 0;
		for (int i = 1; i < number; i++) {
			if (number % i == 0) {
				sum += i;
			}
		}
		// Check if the sum is greater than number
		if (sum > number){
			System.out.print(number + " is an Abundant Number");
		} else {
			System.out.print(number + " is not an Abundant Number");
		}
	}
}