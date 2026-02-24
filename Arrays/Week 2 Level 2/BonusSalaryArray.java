import java.util.Scanner;
public class BonusSalaryArray{
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Initialize the arrays needed
		double[] oldSalary = new double[10];
		double[] yearOfService = new double[10];
		double[] newSalary = new double[10];
		double[] bonus = new double[10];
		// Variable to store the total amounts
		double totalBonus = 0.0,totalOldSalary = 0.0,totalNewSalary = 0.0;
		for (int i =0; i < 10; i++){
			// Getting the salary of the employees 
			System.out.print("Enter the salary of employee " + (i+1)+" : ");
			oldSalary[i] = input.nextDouble();
			// Get the year of service by the employees
			System.out.print("Enter the year of service : ");
			yearOfService[i] = input.nextDouble();
			// Check if the inputs are valid or enter again if invalid
			if ((oldSalary[i] < 0) || (yearOfService[i] < 0)) {
				System.out.print("Invalid Input.Please enter again");
				i-- ; // i drecement
				continue; 
			}		
		}
		// Loop through the yearOfService array
		for (int i = 0; i < 10; i++) {
			// If the year of service is greater than 5
			if (yearOfService[i] > 5) {
				bonus[i] = oldSalary[i] * 0.05;
			// If the year of service less than 5
			} else {
				bonus[i] = oldSalary[i] * 0.02;
			}
			// To find the new salary
			newSalary[i] = oldSalary[i] + bonus[i];
			// To find the total bonus
			totalBonus += bonus[i];
			// To find the total old salary
			totalOldSalary += oldSalary[i];
			// To find the total new salary
			totalNewSalary += newSalary[i];
		}
		System.out.println("Total Bouns Amount : " + totalBonus);
		System.out.println("Total Old Salary Amount : " + totalOldSalary);
		System.out.println("Total New Salary Amount : " + totalNewSalary);
		
	}
}