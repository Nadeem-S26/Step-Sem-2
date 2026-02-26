import java.util.Scanner ;
public class CheckFirstNumSmall{
	public static void main (String[] args){
		Scanner input = new Scanner (System.in); // Create a input object
		System.out.print("Enter Number 1 : "); // Get number 1 from the user
		double number1 = input.nextDouble();
		System.out.print("Enter Number 2 : "); // Get number 2 from the user
		double number2 = input.nextDouble();
		System.out.print("Enter Number 3 : "); // Get number 3 from the user
		double number3 = input.nextDouble();
		input.close(); // Close the input object
		boolean result;
		// check if number 1 is smallest of all 3	
		if ( number1 < number2 && number1 < number3 ){ 
			result = true ;
		} else{
			result = false ;
		}
		System.out.println("Is the first number the smallest? " + result );
	}
}