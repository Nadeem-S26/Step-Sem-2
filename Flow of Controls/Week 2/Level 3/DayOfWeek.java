import java.util.Scanner;
public class DayOfWeek {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Get input from the user
        System.out.print("Enter month (1 - January, 2 - February, etc.): ");
        int m = input.nextInt();
        System.out.print("Enter day: ");
        int d = input.nextInt();
        System.out.print("Enter year: ");
        int y = input.nextInt();
        input.close();
        // Calculate day of the week using the formulas
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;
        // Output the result
		System.out.println("0 = Sunday, 1 = Monday, ..., 6 = Saturday");
        System.out.println("Day of the Week: " + d0);
    }
}
