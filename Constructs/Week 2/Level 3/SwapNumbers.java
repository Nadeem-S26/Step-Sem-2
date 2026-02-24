import java.util.Scanner;
public class SwapNumbers{
public static void main (String[] args) {
Scanner input = new Scanner (System.in);
System.out.print("Enter number 1 : ");
double number1 = input.nextDouble();
System.out.print("Enter number 2 : ");
double number2 = input.nextDouble();
double temp = number1;
number1 = number2;
number2 = temp;
System.out.println("The Swapped numbers are " + number1 + " and " + number2 );
}
}