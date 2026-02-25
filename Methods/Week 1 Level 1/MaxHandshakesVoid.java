import java.util.Scanner;
public class MaxHandshakesVoid{
	public static void printMaxHandshakes(int maxHandshakes){
		// void function just to print the result
		System.out.println("The Maximum no of Handshakes : "+ maxHandshakes);
	}
	public static void main (String[] args) {
		Scanner input = new Scanner(System.in);
		// Get input from the user
		System.out.print("Enter the no of Students: ");
		int n = input.nextInt();
		input.close();
		// Using formula calculate max handshakes
		int maxHandshakes = (n * (n - 1))/2;
		// Calling the method
		printMaxHandshakes(maxHandshakes);
	}
}