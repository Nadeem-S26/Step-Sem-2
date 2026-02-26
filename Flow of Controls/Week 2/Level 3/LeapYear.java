import java.util.Scanner;
public class LeapYear {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		// Get input from the user
		System.out.print("Enter the year : ");
		int year = input.nextInt();
		// Check if the year is whether greater than1582
		if (year >= 1582) {
			if (year % 100 == 0) {
				System.out.println("It's not a leap year");
			} else if (year % 400 == 0) {
				System.out.println("It's a leap year");
			} else if (year % 4 == 0) {
				System.out.println("It's a leap year");
			} else {
				System.out.println("It's not a leap year");
			}		
		} else {
			System.out.print("Invalid year! Enter a year 1582 or later");
		}
	}
}