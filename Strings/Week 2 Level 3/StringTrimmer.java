import java.util.Scanner;
public class StringTrimmer {
    // Method to find the start and end indices after trimming spaces
    public static int[] findTrimIndices(String text) {
        int start = 0, end = text.length() - 1;
        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }
        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }
        return new int[]{start, end};
    }
    // Method to create a substring using charAt()
    public static String customSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i <= end; i++) {
            result += text.charAt(i);
        }
        return result;
    }
    // Method to compare two strings using charAt()
    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string:");
        String text = input.nextLine();
        input.close();
        int[] indices = findTrimIndices(text);
        String trimmedUsingMethod = customSubstring(text, indices[0], indices[1]);
        String trimmedUsingBuiltIn = text.trim();
        boolean areEqual = compareStrings(trimmedUsingMethod, trimmedUsingBuiltIn);
        System.out.println("Trimmed using custom method: \"" + trimmedUsingMethod + "\"");
        System.out.println("Trimmed using built-in trim(): \"" + trimmedUsingBuiltIn + "\"");
        System.out.println("Are both trims equal? " + areEqual);
    }
}