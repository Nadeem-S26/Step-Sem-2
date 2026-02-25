import java.util.Scanner;
public class MaxHandshakes {
	public static int CalculateHandshake(int n){
		// Using formula calculate the max handshakes
		int maxHandshakes = (n*(n - 1))/2;
		return maxHandshakes; // Return the result
	}
	public static void main (String[] args) {
		Scanner input = new Scanner(System.in);
		// Get input from he user
		System.out.print("Enter the no of Students: ");
		int noOfStudents = input.nextInt();
		input.close();
		// Displaying the results
		System.out.println("The Maximum no of Handshakes : "+ CalculateHandshake(noOfStudents) );
	}
}