import java.util.Scanner;
public class Multiples {
   public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a number : "); // Inputting a number
		int number = input.nextInt(); 
		input.close();
		System.out.println("Multiples of the number " + number + " is : ");
		for (int i = 100; i > 0; --i) {
			if (i % number == 0) {
				// Displaying the multiples
				System.out.print(i + " ");
			}
		}
	}
}