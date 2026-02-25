import java.util.Scanner;
public class UpperCaseComparison {
    // Method to convert lowercase characters to uppercase using ASCII logic
    public static String convertToUpperCase(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') result.append((char) (ch - 32));
			else result.append(ch);
        }
        return result.toString();
    }
    // Method to compare two strings character by character
    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Taking user input
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        input.close();
        String toUpperCase = convertToUpperCase(str);
        String builtInUpperCase = str.toUpperCase();
        // Comparing both results
        boolean areEqual = compareStrings(toUpperCase, builtInUpperCase);
        // Displaying results
        System.out.println("\nUppercase using manual conversion: " + toUpperCase);
        System.out.println("Uppercase using built-in method: " + builtInUpperCase);
        System.out.println("Comparison result: " + areEqual);
    }
}
