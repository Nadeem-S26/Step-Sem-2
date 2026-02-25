import java.util.Scanner;
public class VowelConsonantChecker {
    // Method to check if a character is a vowel, consonant, or not a letter
    public static String checkCharacterType(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char) (ch + 32); // Convert uppercase to lowercase using ASCII values
        }        
        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }
        return "Not a Letter";
    }
    // Method to analyze the string and return a 2D array of characters and their types
    public static String[][] analyzeCharacters(String text) {
        String[][] charTypeArray = new String[text.length()][2];
        
        for (int i = 0; i < text.length(); i++) {
            charTypeArray[i][0] = String.valueOf(text.charAt(i));
            charTypeArray[i][1] = checkCharacterType(text.charAt(i));
        }
        
        return charTypeArray;
    }
    // Method to display the 2D array in a tabular format
    public static void displayCharacterTypes(String[][] charTypeArray) {
        System.out.println("Character | Type");
        System.out.println("----------------");
        
        for (String[] row : charTypeArray) {
            System.out.printf("%9s | %s%n", row[0], row[1]);
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string:");
        String text = input.nextLine();
        input.close();
        String[][] analyzedData = analyzeCharacters(text);
        displayCharacterTypes(analyzedData);
    }
}