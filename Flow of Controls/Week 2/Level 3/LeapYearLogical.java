import java.util.Scanner;
public class LeapYearLogical {
	public static void main(String[] args){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a year : ");
		int year = input.nextInt();
		// Using Bitwise operators ( || or , && and)
		if ((year >= 1582) && ((year % 400 == 0) || (year % 4 == 0) && (year % 100 != 0))) {
			System.out.println("It's a leap year");
		} else {
			System.out.println("It's not a leap year");
		}
	}
}