import java.util.Scanner;
public class FriendsComparsion {
	public static void main (String[] args) {
		Scanner input = new Scanner (System.in);
		//  Initialize the height array with len 3
		double[] height = new double[3];
		// Initialize the age with len 3
		int[] age = new int[3];
		// Using for loop get the input fot age and height
		for (int i = 0; i < 3; i++){
			System.out.print("Enter the height of friend " + (i+1) + " : ");
			height[i] = input.nextDouble();
			System.out.print("Enter the age of friend " + (i+1) + " : ");
			age[i] = input.nextInt();
		}
		// To find the tallest friend
		for ( int i = 0; i < 3; i++) {
			if ((height[i] > height[1]) && (height[i] > height[2])) {
				System.out.println("Friend 1 is Tallest");
			} else if ((height[i] > height[0]) && (height[i] > height[2])){
				System.out.println("Friend 2 is Tallest");
			} else if ((height[i] > height[0]) && (height[i] > height[1])){
				System.out.println("Friend 3 is Tallest");
			}
		} // To find the youngest friend
		for (int i = 0; i < 3; i++) {
			if ((age[i] < age[1]) && (age[i] < age[2])) {
				System.out.println("Friend 1 is Youngest");
			} else if ((age[i] < age [0]) && (age[i] < age[2])) {
				System.out.println("Friend 2 is Youngest");
			} else if ((age[i] > age[0]) && (age[i] > age[1])){
				System.out.println("Friend 3 is Youngest");
			}
		}
	}
}