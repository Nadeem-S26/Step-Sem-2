import java.util.Scanner;
public class SubstringComparison {
	// Method to create a substring using charAt()
    public static String createSubstring(String s1, int start, int end) {
        StringBuilder sb = new StringBuilder();
        for (int i = start; i < end; i++) {
            sb.append(s1.charAt(i));
        }
        return sb.toString();
    }
	public static boolean compareStrings(String s1,String s2) {
		if (s1.length() != s2.length()) return false;
		for(int i = 0; i < s1.length() ; i++){
			if (s1.charAt(i) != s2.charAt(i)) return false;
		} return true;
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
        // Taking user input
        System.out.print("Enter the original string: ");
        String originalString = input.next();
        System.out.print("Enter start index: ");
        int start = input.nextInt();
        System.out.print("Enter end index: ");
        int end = input.nextInt();
		input.close();
		String substringCharAt = createSubstring(originalString,start,end);
		String substringBuiltIn = originalString.substring(start,end);
		// Comparing both substrings
        boolean areEqual = compareStrings(substringCharAt, substringBuiltIn);
        // Displaying results
        System.out.println("Substring using charAt(): " + substringCharAt);
        System.out.println("Substring using built-in substring(): " + substringBuiltIn);
        System.out.println("Comparison result: " + areEqual);
	}

}