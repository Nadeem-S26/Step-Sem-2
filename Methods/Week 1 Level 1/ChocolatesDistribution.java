import java.util.Scanner;
public class ChocolatesDistribution {
	public static int[] findRemainderAndQuotient(int numberOfChildern, int numberOfChocolates) {
		return new int[]{(numberOfChocolates / numberOfChildern),(numberOfChocolates % numberOfChildern)};
	}
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter number of childern : ");
		int numberOfChildern = input.nextInt();
		System.out.print("Enter number of chocolates : ");
		int numberOfChocolates = input.nextInt();
		input.close();
		int[] result = findRemainderAndQuotient(numberOfChildern,numberOfChocolates);
		System.out.println("number of Chocolates each child gets: " + result[0]);
		System.out.println("Remaining Chocolates : " + result[1]);
	}
}