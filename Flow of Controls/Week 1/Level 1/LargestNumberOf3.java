import java.util.Scanner;
public class LargestNumberOf3 {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in); // Create input object
		System.out.print("Enter First Number : "); // Get first number from the user
		double firstNumber = input.nextDouble();
		System.out.print("Enter Second Number : "); // Get second number from the user 
		double secondNumber = input.nextDouble();
		System.out.print("Enter Third Number : "); // Get third number from the user 
		double thirdNumber = input.nextDouble();
		input.close(); // Close the input object
		// Check if first number is largest
		boolean isFirstLargest = firstNumber > secondNumber && firstNumber > thirdNumber;
		// Check if second number is largest
		boolean isSecondLargest = secondNumber > firstNumber && secondNumber > thirdNumber ;
		// Check if third number is largest
		boolean isThirdLargest = thirdNumber > firstNumber && thirdNumber > secondNumber ;
		System.out.println("Is the first number largest? " + isFirstLargest );
		System.out.println("Is the second number largest? " + isSecondLargest );
		System.out.println("Is the third number largest? " + isThirdLargest );
	}

}
			