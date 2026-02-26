import java.util.Scanner;
public class AgeAndHeight{
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.print("Enter Friend 1 Age : ");
		int frnd1Age = input.nextInt();
		System.out.print("Enter Friend 1 height (in cms) : ");
		double frnd1Height = input.nextDouble();
		System.out.print("Enter Friend 2 Age : ");
		int frnd2Age = input.nextInt();
		System.out.print("Enter Friend 2 Height (in cms) : ");
		double frnd2Height = input.nextDouble();
		System.out.print("Enter Friend 3 Age : ");
		int frnd3Age = input.nextInt();
		System.out.print("Enter Friend 3 Height (in cms) : ");
		double frnd3Height = input.nextDouble();
		System.out.print("Youngest friend among 3 : ");
		// Find the youngest of 3 friends
		if ((frnd1Age < frnd2Age) && (frnd1Age < frnd3Age)) {
			System.out.print("Friend 1");
		} else if ((frnd2Age < frnd1Age) && (frnd2Age < frnd3Age)) { 
			System.out.print("Friend 2");
		} else { 
			System.out.print("Friend 3");
		}
		System.out.print("\nTallest friend among 3 : ");
		// Tallest Of 3 Friends
		if ((frnd1Height > frnd2Height) && (frnd1Height > frnd3Height)) {
			System.out.print("Friend 1");
		} else if ((frnd2Height > frnd1Height) && (frnd2Height > frnd3Height)) {
			System.out.print("Friend 2");
		} else {
			System.out.print("Friend 3");
		}
	}
}