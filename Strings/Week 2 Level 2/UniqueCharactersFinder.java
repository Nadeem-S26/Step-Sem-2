import java.util.Scanner;
public class UniqueCharactersFinder {
    // Method to find the length of the text without using the length() method
    public static int findTextLength(String text) {
        int length = 0;
        try {
            while (text.charAt(length) != '\0') { 
                length++;
            }
        } catch (Exception e) {
            // Exception occurs when length surpasses string size
        }
        return length;
    }
    // Method to find unique characters using nested loops
    public static char[] findUniqueCharacters(String text) {
        int textLength = findTextLength(text);
        char[] uniqueCharacters = new char[textLength];
        int uniqueIndex = 0;
        for (int i = 0; i < textLength; i++) {
            char currentChar = text.charAt(i);
            boolean isUnique = true;
            for (int j = 0; j < uniqueIndex; j++) {
                if (uniqueCharacters[j] == currentChar) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                uniqueCharacters[uniqueIndex++] = currentChar;
            }
        }
        return uniqueCharacters;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Taking user input
        System.out.print("Enter a string: ");
        String text = input.nextLine();
        // Finding unique characters
        char[] uniqueChars = findUniqueCharacters(text);
        // Displaying result
        System.out.println("Unique characters in the given string:");
        for (char c : uniqueChars) {
            if (c != '\0') { // Avoid printing empty values
                System.out.print(c + " ");
            }
        }
    }
}
