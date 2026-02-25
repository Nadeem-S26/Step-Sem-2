import java.util.Scanner;
public class BMICalculator {
    // Method to determine BMI status
    public static String getBMIStatus(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 24.9) return "Normal weight";
        else if (bmi < 29.9) return "Overweight";
        else return "Obese";
    }
    // Method to display results in tabular format
    public static void displayResults(String[][] results) {
		int i = 0;
		for (String[] result : results) {
			System.out.println("Person " + (i) + " : ");
			System.out.println ("Height(cm) : " + result[0]);
			System.out.println ("Weight(kg) : " + result[1]);
			System.out.println ("BMI : " + result[2]);
			System.out.println ("Status : " + result[3]);
			System.out.println ();
			i++;
		}
    }
	// Method to compute BMI and status
    public static String[][] computeBMI(double[][] data) {
        String[][] results = new String[10][4];
        for (int i = 0; i < 10; i++) {
            double weight = data[i][0];
            double heightInMeters = data[i][1] / 100; // Convert cm to meters
            double bmi = weight / (heightInMeters * heightInMeters);
            results[i][0] = String.format("%.2f", data[i][1]); // Height
            results[i][1] = String.format("%.2f", data[i][0]); // Weight
            results[i][2] = String.format("%.2f", bmi); // BMI
            results[i][3] = getBMIStatus(bmi); // Status
        }
        return results;
    }
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
		 // 2D array to store weight and height
        double[][] data = new double[10][2];
        // Taking user input for weight and height
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            data[i][0] = input.nextDouble();
            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            data[i][1] = input.nextDouble();
        }
        String[][] results = computeBMI(data);
        displayResults(results);
    }
}