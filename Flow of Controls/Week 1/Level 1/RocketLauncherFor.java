import java.util.Scanner;
public class RocketLauncherFor {
	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter value for count down : ");
		int counter = input.nextInt();
		input.close();
		for (int i = counter ; i > 0 ; i-- ){
			System.out.print(i + "\n");
		}	
		System.out.print("The Rocket has been Launched Succesfully");
	}
}
