import java.util.Scanner;
public class SimpleInterestCalculator {
	public static double calculateSimpleInterest(double principal,double rateOfInterest,double years){
		// Using simple interest formula calculate the simple interest and return it main program
		return (principal * rateOfInterest * years) / 100;
	}
	
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get input from the user
		System.out.print("Enter Principal Amount : ");
		double principal = input.nextDouble();
		System.out.print("Enter Rate Of Interest : ");
		double rateOfInterest = input.nextDouble();
		System.out.print("Enter Years : ");
		double years = input.nextDouble();
		input.close();
		// Calling the method 
		double simpleInterest = calculateSimpleInterest(principal,rateOfInterest,years);
		// Displaying the results 
		System.out.println("The Simple Interest is " + simpleInterest + " for principal - " + principal + " ,rate of interest - " + rateOfInterest + " & years - " + years);
	}
}
		 
		
		