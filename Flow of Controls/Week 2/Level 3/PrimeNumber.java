import java.util.Scanner;
public class PrimeNumber {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a number : ");
		int number = input.nextInt();
        // Initialize the isPrime variable
		boolean isPrime = true ;
		// Numbers less than or equal to 1 are not prime
		if (number <= 1) isPrime = false;
		else {
			for (int i = 2; i < number; i++) {
				if (number % i == 0) {
					// Found a divisor, so not a prime number
					isPrime = false;
					break;
				}
			}
		}
		if (isPrime) System.out.println(number + " is a prime number");
		else System.out.println(number + " is not a prime number");
	}
}
			