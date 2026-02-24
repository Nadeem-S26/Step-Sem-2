import java.util.Scanner;
public class TotalOfArray {
	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		// Initailize the array variable with len 10
		double[] array = new double[10];
		// Also initialize variable total and index
		double total = 0.0;
		int index = 0;
		// Using a infinite while loop
		while (true) {
			// Get the number from the user
			System.out.print("Enter a number : ");
			double number = input.nextDouble();
			// Checks if the number lesser than or equal to 0
			// And exits the loop
			if (number <= 0){
				break;
			} // Exits the loop if the index reachs 10
			if (index >= 10){
				System.out.println("Maximum elements reached");
				break;
			}
			// Assign the value for the respective index
			array[index] = number;
			index++;
		} // finds the total of the array (sum)
		for (int i = 0; i < array.length; i++) {
			total += array[i];
		}
		System.out.println("Total of Number : " + total);
	}
}