import java.util.Scanner;
public class TextProcessor {
    // Method to split text into words without using split()
    public static String[] splitText(String text) {
        String[] words = new String[text.length()]; 
        int index = 0;
        StringBuilder word = new StringBuilder();
        
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                word.append(ch);
            } else if (word.length() > 0) {
                words[index++] = word.toString();
                word.setLength(0);
            }
        }
        if (word.length() > 0) {
            words[index++] = word.toString();
        }

        String[] result = new String[index];
        System.arraycopy(words, 0, result, 0, index);
        return result;
    }
    // Method to find string length without using length() method
    public static int getStringLength(String str) {
        int length = 0;
        for (char ch : str.toCharArray()) {
            length++;
        }
        return length;
    }
    // Method to create a 2D array with words and their lengths
    public static String[][] generateWordLengthArray(String[] words) {
        String[][] wordData = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            wordData[i][0] = words[i];
            wordData[i][1] = String.valueOf(getStringLength(words[i]));
        }
        return wordData;
    }
    // Main function to run the program
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter text:");
        String inputText = input.nextLine();
        input.close();
        String[] words = splitText(inputText);
        String[][] wordData = generateWordLengthArray(words);
        // Display result in tabular format
        System.out.println("Word\tLength");
        for (String[] wordInfo : wordData) {
            System.out.println(wordInfo[0] + "\t" + Integer.parseInt(wordInfo[1]));
        }
    }
}
