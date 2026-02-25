import java.util.Scanner;
public class SpringSeasonMethod{
	public static boolean checkSpring(int day,int month){
		// Check if the month & day comes in range of  Spring Season
		if (month >= 3 && month <= 6) {
			if ((month == 3 && day >= 20) || (month == 6 && day <= 20 ) || (month == 4) || (month == 5))
				return true;
			else 
				return false;
		} else return false;
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// Get input from the user
		System.out.print("Enter day : ");
		int day = input.nextInt();
		System.out.print("Enter month : ");
		int month = input.nextInt();
		input.close();
		// Intialize isSpring variable
		// Callin the method
		boolean isSpring = checkSpring(day,month);
		// If true print the output accdoringly
		if (isSpring) System.out.println("It is Spring Season");
		else System.out.println("It is not Spring Season");
	}
}