import java.util.Scanner;
public class Factors {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the numebr from the user
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		input.close();
		System.out.print("Factors of number " + number + " is : ");
		// Check if the number is perfectly divisible by i
		for (int i = 1; i < number ; i++){
			if (number % i == 0) {
				System.out.print(i + " ");
			}
		}
	}
}