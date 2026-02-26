import java.util.Scanner;
public class FizzBuzz {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		// Get the number from the user
		System.out.print("Enter a number : "); 
		int number = input.nextInt();
		// Check if the number is a positive integer
		if (number > 0){ 
			// Loop from 0 to number 
			for (int i = 0; i <= number; i++) {
				if ((i % 3 == 0) && (i % 5  == 0)){
					// Prints if the number is divisble by 3 & 5
					System.out.print("FizzBuzz\n");
				} else if (i % 3 == 0) {
					// Prints if the number is only divisible by 3
					System.out.print("Fizz\n");
				} else if  (i % 5 == 0){
					// Prints if the number is only divisible by 5
					System.out.print("Buzz\n");
				} else System.out.println(i); // Prints i
			}
		} else {
			System.out.println("The number " + number + " is not a positive integer");
		}
	}
}	