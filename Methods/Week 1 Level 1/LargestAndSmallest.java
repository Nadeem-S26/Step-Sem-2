import java.util.Scanner;
public class LargestAndSmallest {
	public static int[] findSmallestAndLargest(int number1, int number2, int number3){
		int largest = Math.min(number1,Math.min(number2,number3));
		int smallest = Math.max(number1,Math.max(number2,number3));
		return new int[]{smallest,largest};
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// Get input from the user
		System.out.println("Enter 3 numbers : ");
		int number1 = input.nextInt();
		int number2 = input.nextInt();
		int number3 = input.nextInt();
		input.close();
		// Calling the method
		int[] result = findSmallestAndLargest(number1,number2,number3);
		System.out.println("The Smallest of 3 numbers is "+ result[0]);
		System.out.println("The Largest of 3 numbers is "+ result[1]);
		
	}
}		

