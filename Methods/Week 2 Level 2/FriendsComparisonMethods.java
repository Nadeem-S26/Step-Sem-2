import java.util.Scanner;
public class FriendsComparisonMethods {
    // Method to find the youngest friend
    public int findYoungest(int[] ages) {
        int minIndex = 0; // Index of the youngest friend
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[minIndex]) {
                minIndex = i;
            }
        }
        return minIndex; 
    }
    // Method to find the tallest friend
    public int findTallest(double[] heights) {
        int maxIndex = 0; 
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex; 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ages = new int[3];
        double[] heights = new double[3];
        String[] names = {"Amar", "Akbar", "Anthony"}; 
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter the age of " + names[i] + ": ");
            ages[i] = sc.nextInt();
            System.out.print("Enter the height (in cm) of " + names[i] + ": ");
            heights[i] = sc.nextDouble();
        }
        FriendsComparisonMethods comparison = new FriendsComparisonMethods();
        int youngestIndex = comparison.findYoungest(ages);
        System.out.println("The youngest friend is " + names[youngestIndex] + " with age " + ages[youngestIndex] + ".");
        int tallestIndex = comparison.findTallest(heights);
        System.out.println("The tallest friend is " + names[tallestIndex] + " with height " + heights[tallestIndex] + " cm.");
        sc.close(); 
    }
}