import java.util.Scanner;
public class FirstNonRepeatingCharacter {
    public static char findFirstNonRepeatingChar(String str) {
        int[] freq = new int[256]; 
        // Loop through the text to find the frequency of characters
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }
        // Loop through the text again to find the first non-repeating character
        for (int i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] == 1) {
                return str.charAt(i);
            }
        }
        return '\0';
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        input.close();
        char result = findFirstNonRepeatingChar(str);
        if (result != '\0') {
            System.out.println("The first non-repeating character is: " + result);
        } else {
            System.out.println("No non-repeating character found.");
        }
    }
}
