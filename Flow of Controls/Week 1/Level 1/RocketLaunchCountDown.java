import java.util.Scanner;
public class RocketLaunchCountDown {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in); // Create a input object 
		// Get a number for the start of the count down
		System.out.print("Enter the starting number for the count down : "); 
		int counter = input.nextInt();
		input.close(); // Close the input object
		// Using for loop to print the count down 
		for (int i = counter ; i >= 1 ; i-- ){
			System.out.print(i + "\n");
			
		}
		System.out.print("Rocket Launched Successfully");
	}
}
		