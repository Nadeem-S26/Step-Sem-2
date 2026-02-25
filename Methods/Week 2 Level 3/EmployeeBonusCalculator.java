import java.util.Random;

public class EmployeeBonusCalculator {

    // Method to initialize employee salaries and years of service
    public static double[][] initializeEmployeeData(int numEmployees) {
        double[][] data = new double[numEmployees][2];
        Random random = new Random();

        for (int i = 0; i < numEmployees; i++) {
            // Generate a random 5-digit salary between 10000 and 99999
            data[i][0] = 10000 + random.nextInt(90000);
            // Generate random years of service between 1 and 10
            data[i][1] = 1 + random.nextInt(10);
        }

        return data;
    }

    // Method to calculate the bonus and new salary
    public static double[][] calculateBonusAndNewSalary(double[][] employeeData) {
        double[][] updatedData = new double[employeeData.length][2];

        for (int i = 0; i < employeeData.length; i++) {
            double oldSalary = employeeData[i][0];
            double yearsOfService = employeeData[i][1];
            double bonusPercentage = yearsOfService > 5 ? 5 : 2;
            double bonusAmount = (bonusPercentage / 100) * oldSalary;

            updatedData[i][0] = oldSalary + bonusAmount; // New Salary
            updatedData[i][1] = bonusAmount; // Bonus Amount
        }

        return updatedData;
    }

    // Method to calculate and display the summary
    public static void displaySummary(double[][] employeeData, double[][] updatedEmployeeData) {
        double totalOldSalary = 0, totalNewSalary = 0, totalBonusAmount = 0;

        System.out.printf("%-10s %-15s %-15s %-15s %-15s %-15s%n", "Emp#", "Old Salary", "Years of Service", "Bonus (%)", "Bonus Amount", "New Salary");
        for (int i = 0; i < employeeData.length; i++) {
            double oldSalary = employeeData[i][0];
            double yearsOfService = employeeData[i][1];
            double bonusAmount = updatedEmployeeData[i][1];
            double newSalary = updatedEmployeeData[i][0];
            double bonusPercentage = yearsOfService > 5 ? 5 : 2;

            totalOldSalary += oldSalary;
            totalNewSalary += newSalary;
            totalBonusAmount += bonusAmount;

            System.out.printf("%-10d %-15.2f %-15.0f %-15.0f %-15.2f %-15.2f%n",
                              i + 1, oldSalary, yearsOfService, bonusPercentage, bonusAmount, newSalary);
        }

        System.out.println("\nSummary:");
        System.out.printf("Total Old Salary: %.2f%n", totalOldSalary);
        System.out.printf("Total New Salary: %.2f%n", totalNewSalary);
        System.out.printf("Total Bonus Amount: %.2f%n", totalBonusAmount);
    }

    // Main program placed at the end
    public static void main(String[] args) {
        int numEmployees = 10;
        double[][] employeeData = initializeEmployeeData(numEmployees);
        double[][] updatedEmployeeData = calculateBonusAndNewSalary(employeeData);
        displaySummary(employeeData, updatedEmployeeData);
    }
}
