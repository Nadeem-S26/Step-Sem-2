import java.util.Scanner;
public class CharacterFrequency3 {
    public static String[] findFrequency(String text) {
        char[] chars = text.toCharArray();
        int[] frequency = new int[chars.length];
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                frequency[i] = 1;
                for (int j = i + 1; j < chars.length; j++) {
                    if (chars[i] == chars[j]) {
                        frequency[i]++;
                        chars[j] = '0';
                    }
                }
            }
        }
        int count = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                count++;
            }
        }
        String[] result = new String[count];
        int index = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                result[index++] = chars[i] + " -> " + frequency[i];
            }
        }

        return result;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();
        String[] frequencyArray = findFrequency(text);
        System.out.println("Character Frequencies:");
        for (String entry : frequencyArray) {
            System.out.println(entry);
        }

        input.close();
    }
}