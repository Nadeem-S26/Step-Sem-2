import java.util.Scanner;
public class Bonus {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter the salary : "); // Get the salary from the user
		double salary = input.nextDouble();
		// Get the year of service
		System.out.print("Enter the year of service : "); 
		double yearOfService = input.nextDouble();
		input.close();
		double bonus;
		// 5% bonus for employees with 5+ year of service
		double bonusPercent = 0.05; 
		// Calculate bonus if the condition is met
		if (yearOfService > 5) {
			bonus = salary * bonusPercent; 
			System.out.println("The bonus amount is " + bonus + " for the salary is " + salary + " and years of service is " + yearOfService);
		} else System.out.print("The employee's year of service is less than 5 years");
	}
}