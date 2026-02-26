import java.util.Scanner;
public class RocketLauncherWhile {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.print("Enter value for count down : ");
		int counter = input.nextInt();
		input.close();
		while (counter > 0) {
 			System.out.print(counter + "\n");
			counter-- ;
		}
		System.out.print("The Rocket is Launched Successfully");
	}
}