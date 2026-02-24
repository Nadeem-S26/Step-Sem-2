import java.util.Scanner;
public class FactorArray {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);\\
		// Get the number from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		// Initialize the max factor with 10
		int maxFactor = 10;
		// Initialize array factors with len maxFactor
		int[] factors = new int[maxFactor];
		// Initialize index variable
		int index = 0;
		// Using for loop
		for (int i = 1; i < number; i++) {
			// Check if the number is divisible by i
			if (number % i == 0) {
				// Check if the index is equal maxFactor
				if (index == maxFactor) {
					maxFactor *= 2;
					// Initialize temp array with len maxFactor 
					int[] temp = new int[maxFactor];
					// copy factors elements to temp array
					System.arraycopy(factors,0,temp,0,maxFactor);
					factors = temp;
				}
				factors[index++] = i ;
			}
		} // Displaying the results
		System.out.print("Factors of " + number + " is : " );
		for (int i = 0; i < index; i++){
			System.out.print(factors[i] + " ");
		}
	}
}
		