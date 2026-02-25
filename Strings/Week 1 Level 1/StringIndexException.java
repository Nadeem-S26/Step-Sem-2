import java.util.Scanner;
public class StringIndexException {
    // Method to generate StringIndexOutOfBoundsException
    public static void generateException(String str) {
        int outOfBoundsIndex = str.length();
        System.out.println("Accessing index " + outOfBoundsIndex);
        System.out.println("Character at index: " + str.charAt(outOfBoundsIndex));
    }
    // Method to handle StringIndexOutOfBoundsException using try-catch
    public static void handleException(String str) {
        int outOfBoundsIndex = str.length(); 
        try {
            System.out.println("Accessing index " + outOfBoundsIndex);
            System.out.println("Character at index: " + str.charAt(outOfBoundsIndex));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception caught: Index out of bounds!");
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Taking user input
        System.out.print("Enter a string: ");
        String str = input.next();
        input.close();
        System.out.println("\nDemonstrating StringIndexOutOfBoundsException...");
        try {
            generateException(str); // Generates the exception
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }
        System.out.println("\nHandling the Exception...");
        handleException(str); // Calls method with exception handling
    }
}
