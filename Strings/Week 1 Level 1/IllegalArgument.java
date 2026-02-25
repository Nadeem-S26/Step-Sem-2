import java.util.Scanner;
public class IllegalArgument {
    // Method to generate IllegalArgumentException
    public static void generateException(String str, int start, int end) {
        System.out.println("Attempting to create substring from index " + start + " to " + end);
        System.out.println("Substring: " + str.substring(start, end));
    }
    // Method to handle IllegalArgumentException with try-catch
    public static void handleException(String str, int start, int end) {
        try {
            System.out.println("Attempting to create substring from index " + start + " to " + end);
            System.out.println("Substring: " + str.substring(start, end));
        } catch (RuntimeException e) {
            System.out.println("Caught a RuntimeException: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        // Taking user input
        System.out.print("Enter a string: ");
        String str = input.next();
        System.out.print("Enter start index: ");
        int start= input.nextInt();
        System.out.print("Enter end index: ");
        int end = input.nextInt();
        input.close();
        System.out.println("\nDemonstrating IllegalArgumentException...");
        try {
            generateException(str,start,end); // Generates the exception
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }
        System.out.println("\nHandling the Exception...");
        handleException(str,start,end); // Handles the exception safely
    }
}
