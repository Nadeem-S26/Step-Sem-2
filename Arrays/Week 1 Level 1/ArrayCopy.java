import java.util.Scanner;
public class ArrayCopy{
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get no of rows and columns from the user
		System.out.println("Enter rows and columns : ");
		int rows = input.nextInt();
		int columns = input.nextInt();
		// Initialize 2D Array and 1D Array 
		int[][] Array2D = new int[rows][columns];
		int[] Array1D = new int[rows * columns];
		// Get input from the user for 2D Array
		System.out.println("Enter the value for the 2D Array : ");
		for (int i = 0 ; i < rows; i++){
			for (int j = 0; j < columns; j++){
				System.out.print("Element(" + (i+1) +")(" + (j+1)+ "): "); 
				Array2D[i][j] = input.nextInt();
			}
		}
		input.close();
		// Initialize variable index
		int index = 0;
		for (int i = 0;i < rows; i++) {
			for (int j = 0; j < columns; j++) {
				// Copy the values of 2D Array
				Array1D[index] = Array2D[i][j];
				index++; // increment index
			}
		}
		// Displaying the values of the 1D Array 
		System.out.println("Elements of 1D Array : ");
		for (int i = 0; i < Array1D.length; i++) {
			System.out.print(Array1D[i] + " ");
		}
	}
}				