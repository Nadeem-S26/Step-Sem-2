import java.util.Random;
import java.util.Scanner;
public class VotingEligibilityChecker {
    // Method to generate random 2-digit ages for students
    public static int[] generateAges(int numStudents) {
        Random rand = new Random();
        int[] ages = new int[numStudents];
        for (int i = 0; i < numStudents; i++) {
            ages[i] = rand.nextInt(82) - 10;
        }
        return ages;
    }
    // Method to check voting eligibility based on age
    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);
            result[i][1] = (ages[i] < 0) ? "Invalid Age" : (ages[i] >= 18) ? "Can Vote" : "Cannot Vote";
        }
        return result;
    }
    // Method to display the voting eligibility data in tabular format
    public static void displayResults(String[][] data) {
        System.out.println("Age | Voting Eligibility");
        System.out.println("------------------------");
        for (String[] row : data) {
            System.out.printf("%3s | %s%n", row[0], row[1]);
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of students:");
        int numStudents = input.nextInt();
        input.close();
        int[] ages = generateAges(numStudents);
        String[][] eligibilityData = checkVotingEligibility(ages);
        displayResults(eligibilityData);
    }
}