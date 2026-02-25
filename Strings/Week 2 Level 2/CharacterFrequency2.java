import java.util.Scanner;
public class CharacterFrequency2 {
    // Method to find unique characters in a string
    public static char[] findUniqueCharacters(String text) {
        StringBuilder uniqueChars = new StringBuilder();
        // Loop through the text to find unique characters
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (uniqueChars.indexOf(String.valueOf(ch)) == -1) {
                uniqueChars.append(ch);
            }
        }
        return uniqueChars.toString().toCharArray();
    }
    // Method to find frequency of unique characters
    public static String[][] findFrequency(String text) {
        char[] uniqueChars = findUniqueCharacters(text);
        int[] frequency = new int[256];
        // Loop through text to compute frequencies
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            frequency[ch]++;
        }
        // Store unique characters and their frequencies in a 2D array
        String[][] result = new String[uniqueChars.length][2];
        for (int i = 0; i < uniqueChars.length; i++) {
            result[i][0] = String.valueOf(uniqueChars[i]);
            result[i][1] = String.valueOf(frequency[uniqueChars[i]]);
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        input.close();
        String[][] frequencyArray = findFrequency(str);
        System.out.println("Character Frequencies:");
        for (String[] entry : frequencyArray) {
            System.out.println(entry[0] + " => " + entry[1]);
        }
    }
}