import java.util.Scanner;
public class CalculateBmi{
	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		// Get the height and weight from the user
		System.out.print("Enter Weight (in kgs) : ");
		double weight = input.nextDouble();
		System.out.print("Enter Height (in cms) : ");
		double heightCms = input.nextDouble();
		input.close();
		// Converrt cms to meters
		double heightMeters = heightCms / 100.0;
		double bmi = weight / (heightMeters * heightMeters);
		System.out.println("BMI Value : " + bmi);
		// Check the range of the bmi value and display status
		if (bmi <= 18.4) {
			System.out.println("Underweight");
		} else if (bmi >= 18.5 && bmi <= 24.9) {
			System.out.println("Normal");
		} else if (bmi >= 25.0 && bmi <= 39.9) {
			System.out.println("Overweught");
		} else {
			System.out.println("Obese");
		}
	}
}	