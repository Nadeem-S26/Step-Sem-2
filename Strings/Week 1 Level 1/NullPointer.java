public class NullPointer{
    // Method to generate NullPointerException
    public static void generateException() {
        String text = null; // Initialize to null
        // Attempting to call a method on a null object
        System.out.println(text.length());
    }
    // Method to handle NullPointerException using try-catch
    public static void handleException() {
        String text = null;
        try {
            System.out.println(text.length()); // Potential NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Caught a NullPointerException: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        System.out.println("Demonstrating NullPointerException :");
        try {
            generateException(); // Generates the exception
        } catch (NullPointerException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }

        System.out.println("\nHandling the Exception:");
        handleException(); // Calls method with exception handling
    }
}
