import java.util.Scanner;
public class AnagramCheck {
    public static boolean areAnagrams(String text1, String text2) {
        text1 = text1.replaceAll("\\s+", "").toLowerCase();
        text2 = text2.replaceAll("\\s+", "").toLowerCase();
        // Check if the lengths are equal
        if (text1.length() != text2.length()) {
            return false;
        }
        // Create an array to store frequency of characters
        int[] frequency = new int[256]; 
        // Count character frequency for text1
        for (char c : text1.toCharArray()) {
            frequency[c]++;
        }
        // Reduce character frequency for text2
        for (char c : text2.toCharArray()) {
            frequency[c]--;
        }
        // If any character frequency is not zero, texts are not anagrams
        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
		// Take input from the user
        System.out.print("Enter first text: ");
        String text1 = input.nextLine();
        System.out.print("Enter second text: ");
        String text2 = input.nextLine();
        boolean result = areAnagrams(text1, text2);
        System.out.println("Are the texts anagrams? " + result);
        input.close();
    }
}