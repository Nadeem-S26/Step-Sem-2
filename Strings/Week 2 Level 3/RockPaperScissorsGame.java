import java.util.Scanner;
public class RockPaperScissorsGame {
    // Method to generate the computer's choice
    public static String getComputerChoice() {
        String[] choices = {"Rock", "Paper", "Scissors"};
        return choices[(int) (Math.random() * 3)];
    }
    // Method to determine the winner
    public static String determineWinner(String userChoice, String computerChoice) {
        if (userChoice.equals(computerChoice)) {
            return "Draw";
        }
        if ((userChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
            (userChoice.equals("Scissors") && computerChoice.equals("Paper")) ||
            (userChoice.equals("Paper") && computerChoice.equals("Rock"))) {
            return "User Wins";
        }
        return "Computer Wins";
    }
    // Method to calculate win percentages
    public static String[][] calculateStats(int userWins, int computerWins, int totalGames) {
        String[][] stats = new String[2][2];
        stats[0][0] = "User Wins";
        stats[0][1] = String.format("%.2f%%", (userWins * 100.0) / totalGames);
        stats[1][0] = "Computer Wins";
        stats[1][1] = String.format("%.2f%%", (computerWins * 100.0) / totalGames);
        return stats;
    }
    // Method to display results in tabular format
    public static void displayResults(String[][] results) {
        System.out.println("Game | User Choice | Computer Choice | Result");
        System.out.println("--------------------------------------------");
        for (String[] row : results) {
            System.out.printf("%4s | %11s | %15s | %s%n", row[0], row[1], row[2], row[3]);
        }
    }
    // Method to display win statistics
    public static void displayStats(String[][] stats) {
        System.out.println("\nWinning Percentage:");
        System.out.println("-------------------");
        for (String[] row : stats) {
            System.out.printf("%13s | %s%n", row[0], row[1]);
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of games:");
        int numGames = input.nextInt();
        input.nextLine(); // Consume newline
        String[][] results = new String[numGames][4];
        int userWins = 0, computerWins = 0;
        for (int i = 0; i < numGames; i++) {
            System.out.println("Enter your choice (Rock, Paper, Scissors):");
            String userChoice = input.nextLine();
            String computerChoice = getComputerChoice();
            String result = determineWinner(userChoice, computerChoice);
            if (result.equals("User Wins")) userWins++;
            if (result.equals("Computer Wins")) computerWins++;
            results[i][0] = String.valueOf(i + 1);
            results[i][1] = userChoice;
            results[i][2] = computerChoice;
            results[i][3] = result;
        }
        input.close();
        displayResults(results);
        String[][] stats = calculateStats(userWins, computerWins, numGames);
        displayStats(stats);
    }
}