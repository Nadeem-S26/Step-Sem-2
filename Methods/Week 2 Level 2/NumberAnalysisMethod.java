import java.util.Scanner;
public class NumberAnalysisMethod{
    // Method to check if a number is positive or negative
   public static boolean isPositive(int num) {
        return num >= 0;
    }
    // Method to check if a number is even or odd
   public static boolean isEven(int num) {
        return num % 2 == 0;
    }
    // Method to compare two numbers
    public static int compare(int num1, int num2) {
        if (num1 > num2) return 1;
        if (num1 == num2) return 0;
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }
        for (int num : numbers) {
            if (isPositive(num)) {
                System.out.print(num + " is positive ");
                if (isEven(num)) {
                    System.out.println("and even.");
                } else {
                    System.out.println("and odd.");
                }
            } else {
                System.out.println(num + " is negative.");
            }
        }
        int comparisonResult = compare(numbers[0], numbers[4]);
        System.out.print("Comparison of first and last elements: ");
        if (comparisonResult == 1) {
            System.out.println("First is greater than last.");
        } else if (comparisonResult == 0) {
            System.out.println("First is equal to last.");
        } else {
            System.out.println("First is less than last.");
        }
        sc.close();
    }
}