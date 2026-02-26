import java.util.Scanner;
public class PowerOfNumber {
   public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a number : "); // Inputting base number 
		int number = input.nextInt();
		System.out.print("Enter power: "); // Inputting power 
		int power = input.nextInt();
		input.close();
		int result = 1;
		for (int i = 1; i <= power; i++) 
		{ 
			result = result * number; // Finding  result
		}
		System.out.println("The power of the number " + number + " is " + result); // Displaying Result
   }
}