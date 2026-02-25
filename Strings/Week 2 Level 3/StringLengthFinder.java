import java.util.Scanner;
public class StringLengthFinder {
    // Method to find string length without using length() method
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // Exception occurs when index goes out of bounds
        }
        return count; // Return the counted length
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = input.next(); // Read user input
        int calculatedLength = findLength(str);
        int actualLength = str.length(); 
        System.out.println("Calculated Length: " + calculatedLength);
        System.out.println("Actual Length using length() method: " + actualLength);
        input.close();
    }
}