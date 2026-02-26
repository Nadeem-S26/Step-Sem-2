import java.util.Scanner;
public class CheckSpringSeason {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter month : ");
		int month = input.nextInt();
		System.out.print("Enter day : ");
		int day = input.nextInt();
		input.close();
		if (month >= 3 && month <= 6) {
			if ((month == 3 && day >= 20) || (month == 6 && day <= 20) || (month == 4) || (month == 5)) {			
				System.out.print("It's a Spring Season");

			} else {
				System.out.print("It's not Spring Season ");
			}
		} else {
			System.out.print("It's not Spring Season");
		}
	}
}	