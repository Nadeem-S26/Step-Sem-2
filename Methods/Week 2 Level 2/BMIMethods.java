import java.util.Scanner;
public class BMIMethods{
    // Method to calculate BMI and populate the array
    static void calculateBMI(double[][] data) {
        for (int i = 0; i < data.length; i++) {
            double weight = data[i][0];
            double heightInMeters = data[i][1] / 100; 
            double bmi = weight / (heightInMeters * heightInMeters);
            data[i][2] = bmi;
        }
    }
    static String getBMIStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            return "Normal weight";
        } else if (bmi >= 25 && bmi < 29.9) {
            return "Overweight";
        } else {
            return "Obesity";
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] teamData = new double[10][3]; 
        System.out.println("Enter weight (kg) and height (cm) for 10 team members:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Weight of Employee " + (i+1) +" (kg): ");
            teamData[i][0] = scanner.nextDouble();
            System.out.print("Height of Employee " + (i+1) +" (cm): ");
            teamData[i][1] = scanner.nextDouble();
        }
        calculateBMI(teamData);
        for (int i = 0; i < 10; i++) {
            double bmi = teamData[i][2];
            String status = getBMIStatus(bmi);
            System.out.println("Weight of Employee " + (i+1) +" : " + teamData[i][0] + ", Height of Employee " + (i+1) +" : " + teamData[i][1] + ", BMI: " + bmi + ", Status: " + status);
        }
        scanner.close();
    }
}