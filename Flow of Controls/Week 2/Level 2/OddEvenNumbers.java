import java.util.Scanner;
public class OddEvenNumbers {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		 System.out.print("Enter the limit : ");// Get the limit from the user
		 int number = input.nextInt();
		 input.close();
		 if (number > 0) { //Check if the number is greater than 0
			System.out.print("Odd numbers : " );
			for (int i = 1; i <= number; i++) { //Using for loop
			    // To display the odd numbers
				if (i % 2 != 0) System.out.print(i + " "); 
			}
			System.out.print("\nEven numbers : ");
			for (int i = 1; i <= number; i++) { //Using for loop
				//To display even numbers
				if (i % 2 == 0) System.out.print(i + " "); 
			}
		} else {
			System.out.print("The number "+ number + " is not a natural number");
		}
	}	
}			
	