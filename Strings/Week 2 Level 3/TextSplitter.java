import java.util.Scanner;
public class TextSplitter {
    // Method to find length of a string without using length() method
    public static int getStringLength(String text) {
        int length = 0;
        for (char c : text.toCharArray()) {
            length++;
        }
        return length;
    }
    // Method to split text into words using charAt() without using split() method
    public static String[] customSplit(String text) {
        int length = getStringLength(text);
        int spaceCount = 0;
        // Count spaces to determine number of words
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceCount++;
            }
        }
        // Array to store space indexes
        int[] spaceIndexes = new int[spaceCount];
        int index = 0;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndexes[index++] = i;
            }
        }
        // Array to store words
        String[] words = new String[spaceCount + 1];
        int start = 0;
        for (int i = 0; i < spaceCount; i++) {
            words[i] = text.substring(start, spaceIndexes[i]);
            start = spaceIndexes[i] + 1;
        }
        words[spaceCount] = text.substring(start);

        return words;
    }
    // Method to compare two arrays of words
    public static boolean compareWordArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter text: ");
        String inputText = input.nextLine();
        // Using custom split method
        String[] customWords = customSplit(inputText);
        // Using built-in split() method
        String[] builtInWords = inputText.split(" ");
        // Comparing the results
        boolean isEqual = compareWordArrays(customWords, builtInWords);
        // Displaying results
        System.out.println("Custom Split Output:");
        for (String word : customWords) {
            System.out.println(word);
        }
        System.out.println("\nBuilt-in Split Output:");
        for (String word : builtInWords) {
            System.out.println(word);
        }
        System.out.println("\nAre both methods producing the same result? " + isEqual);
    }
}