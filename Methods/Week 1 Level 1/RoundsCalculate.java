import java.util.Scanner;
public class RoundsCalculate{
	public static double calculateRounds (double perimeter) {
		double distance = 5000;
		// Calculate the no of rounds
		double rounds = distance / perimeter;
		return rounds;
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// Get the 3 sides from the user
		System.out.print("Enter length of side 1 : ");
		double side1 = input.nextDouble();
		System.out.print("Enter length of side 2 : ");
		double side2 = input.nextDouble();
		System.out.print("Enter length of side 3 : ");
		double side3 = input.nextDouble();
		input.close();
		// Calculate the perimeter of triangular park
		double perimeter = side1 + side2 + side3;
		System.out.printf("The Rounds to complete 5 km run is %.2f\n",calculateRounds(perimeter));
	}
}
		