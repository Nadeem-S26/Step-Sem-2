import java.util.Scanner;
public class GreatestFactor {
	public static void main(String[] args){
		Scanner input = new Scanner (System.in);
		// Get the numebr from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		input.close();
		int greatestFactor = 1;
		// Loop that runs from last but one till 1 as in i = number - 1 to i = 1
		for (int i = number - 1; i >= 1; i--){
			if (number % i == 0) {
				greatestFactor *= i; // Assign i to greatestFactor
				break;
			}
		}
		System.out.print("The Greatest Factor of number " + number + " is " + greatestFactor);
	}
}
			