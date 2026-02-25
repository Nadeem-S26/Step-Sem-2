import java.util.Scanner;
public class TextProcessor2 {
    // Method to split text into words using charAt()
    public static String[] splitText(String text) {
        int wordCount = 1;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }
        String[] words = new String[wordCount];
        int index = 0;
        String temp = "";
        
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                words[index++] = temp;
                temp = "";
            } else {
                temp += text.charAt(i);
            }
        }
        words[index] = temp;
        return words;
    }
    // Method to find the length of a string without using length()
    public static int findStringLength(String str) {
        int count = 0;
        for (char c : str.toCharArray()) {
            count++;
        }
        return count;
    }
    // Method to create a 2D array with words and their lengths
    public static String[][] generateWordLengthArray(String[] words) {
        String[][] wordLengthArray = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            wordLengthArray[i][0] = words[i];
            wordLengthArray[i][1] = String.valueOf(findStringLength(words[i]));
        }
        return wordLengthArray;
    }
    // Method to find the shortest and longest word
    public static int[] findShortestAndLongest(String[][] wordLengthArray) {
        int minLength = Integer.MAX_VALUE, maxLength = Integer.MIN_VALUE;
        String shortestWord = "", longestWord = "";

        for (String[] wordData : wordLengthArray) {
            int length = Integer.parseInt(wordData[1]);
            if (length < minLength) {
                minLength = length;
                shortestWord = wordData[0];
            }
            if (length > maxLength) {
                maxLength = length;
                longestWord = wordData[0];
            }
        }
        System.out.println("Shortest word: " + shortestWord + " (Length: " + minLength + ")");
        System.out.println("Longest word: " + longestWord + " (Length: " + maxLength + ")");
        return new int[]{minLength, maxLength};
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter text:");
        String text = input.nextLine();
        input.close();
        String[] words = splitText(text);
        String[][] wordLengthArray = generateWordLengthArray(words);
        findShortestAndLongest(wordLengthArray);
    }
}