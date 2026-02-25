import java.util.Scanner;
public class RemainderAndQuotient {
	public static int[] findRemainderAndQuotient(int number, int divisor) {
		return new int[]{(number/divisor),(number%divisor)};
	}
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter a number : ");
		int number = input.nextInt();
		System.out.print("Enter divisor : ");
		int divisor = input.nextInt();
		input.close();
		int[] result = findRemainderAndQuotient(number,divisor);
		System.out.println("Quotient : " + result[0]);
		System.out.println("Remainder : " + result[1]);
	}
}