import java.util.Scanner;
public class ArrayIndexException {
    // Method to generate ArrayIndexOutOfBoundsException
    public static void generateException(String[] names, int index) {
        System.out.println("Attempting to access index: " + index);
        System.out.println("Name at index: " + names[index]);
    }
    // Method to handle ArrayIndexOutOfBoundsException using try-catch
    public static void handleException(String[] names, int index) {
        try {
            System.out.println("Attempting to access index: " + index);
            System.out.println("Name at index: " + names[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: Index out of range!");
        } catch (RuntimeException e) {
            System.out.println("Caught a RuntimeException: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Taking user input for the array size
        System.out.print("Enter the number of names: ");
        int len = input.nextInt();
        input.nextLine(); 
        String[] names = new String[len]; //Initialize names array
        for (int i = 0; i < len; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = input.nextLine();
        }
        // Taking user input for index access
        System.out.print("Enter an index to access: ");
        int index = input.nextInt();
        input.close();
        System.out.println("\nDemonstrating ArrayIndexOutOfBoundsException...");
        try {
            generateException(names,index); // Generates the exception
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }
        System.out.println("\nHandling the Exception...");
        handleException(names, index); // Handles the exception safely
    }
}