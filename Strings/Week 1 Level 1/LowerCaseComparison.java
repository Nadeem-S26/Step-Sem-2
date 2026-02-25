import java.util.Scanner;
public class LowerCaseComparison {
    // Method to convert uppercase characters to lowercase using ASCII logic
    public static String convertToLowerCase(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                result.append((char) (ch + 32)); 
            } else {
                result.append(ch); 
            }
        }
        return result.toString();
    }
    // Method to compare two strings character by character
    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Taking user input
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        input.close();
        String toLowerCase = convertToLowerCase(str);
        String builtInLowerCase = str.toLowerCase();
        // Comparing both results
        boolean areEqual = compareStrings(toLowerCase, builtInLowerCase);
        // Displaying results
        System.out.println("\nLowercase using manual conversion: " + toLowerCase);
        System.out.println("Lowercase using built-in method: " + builtInLowerCase);
        System.out.println("Comparison result: " + areEqual);
    }
}
