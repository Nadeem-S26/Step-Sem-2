import java.util.Scanner;
public class CharacterFrequency {
    public static int[][] findFrequency(String text) {
        int[] frequency = new int[256];
        // Loop through the text to count frequency of characters
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            frequency[ch]++;
        }
        // Count unique characters
        int count = 0;
        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                count++;
            }
        }
        // Store characters and their frequencies in a 2D array
        int[][] result = new int[count][2];
        int index = 0;
        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                result[index][0] = i;
                result[index][1] = frequency[i];
                index++;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        input.close();
        int[][] frequencyArray = findFrequency(str);
        System.out.println("Character Frequencies:");
        for (int[] entry : frequencyArray) {
            System.out.println((char) entry[0] + " => " + entry[1]);
        }
    }
}