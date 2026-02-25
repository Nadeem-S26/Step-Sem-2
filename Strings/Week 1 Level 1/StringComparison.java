import java.util.Scanner;
public class StringComparison {
	// boolean methods to find the strings are equal
	public static boolean compare(String s1,String s2){
		boolean result = true;
		if(s1.length() != s2.length()) result = false;
		for (int i = 0; i < s1.length();i++){
			if (s1.charAt(i) == s2.charAt(i)) result = true;
			else {
				result = false;
				break;
			}
		}
		return result;
	}
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// Getting input from the user
		System.out.print("Enter String 1 : ");
		String str1 = input.next();
		System.out.print("Enter String 1 : ");
		String str2 = input.next();
		input.close();
		// calling the method
		boolean compareResult = compare(str1,str2);
		// Using built-inn function equals
		boolean equalResult = str1.equals(str2);
		// Displaying results
        System.out.println("Comparison using charAt(): " + compareResult);
        System.out.println("Comparison using equals(): " + equalResult);
        System.out.println("Results match: " + (compareResult == equalResult));
	}
}