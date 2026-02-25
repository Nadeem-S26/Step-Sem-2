import java.util.Scanner;
public class CharArrayComparison {
	// Method to create a array from string characters
    public static char[] stringtoArray(String s1) {
        char[] characters = new char[s1.length()];
        for (int i = 0; i < s1.length(); i++) {
            characters[i] = s1.charAt(i);
        }
        return characters;
    } // compare both arrays
	public static boolean compareArrays(char[] arr1,char[] arr2) {
		if (arr1.length != arr2.length) return false;
		for(int i = 0; i < arr1.length ; i++){
			if (arr1[i] != arr2[i]) return false;
		} return true;
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
        // Taking user input
        System.out.print("Enter the original string: ");
        String str = input.next();
		input.close();
		char[] charArray = stringtoArray(str);		
		char[] charArrayBuiltIn= str.toCharArray();
		// Comparing both array method call
        boolean areEqual = compareArrays(charArray,charArrayBuiltIn);
        // Displaying results
        System.out.println("Characters using user-defined method: " + new String(charArray));
        System.out.println("Characters using built-in toCharArray(): " + new String(charArrayBuiltIn));
        System.out.println("Comparison result: " + areEqual);
	}

}