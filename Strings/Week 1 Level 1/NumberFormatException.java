import java.util.Scanner;
public class NumberFormatException {
    // Method to generate NumberFormatException
    public static void generateException(String text) {
        System.out.println("Attempting to parse: " + text);
        int number = Integer.parseInt(text);
        System.out.println("Parsed number: " + number);
    }
    // Method to handle NumberFormatException with try-catch
    public static void handleException(String text) {
        try {
            System.out.println("Attempting to parse: " + text);
            int number = Integer.parseInt(text);
            System.out.println("Parsed number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: Input is not a valid number.");
        } catch (RuntimeException e) {
            System.out.println("Caught a RuntimeException: " + e);
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Taking user input
        System.out.print("Enter a number: ");
        String str = input.nextLine();
        input.close();
        try {
            generateException(str); // Generates the exception
        } catch (NumberFormatException e) {
            System.out.println("Exception caught in main: " + e);
        }
        handleException(str); // Calls method with exception handling
    }
}
