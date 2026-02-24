import java.util.Scanner;
public class Division {
public static void main(String[] args ){
Scanner input = new Scanner (System.in);
System.out.print("Enter the 1st Operand : ");
double operand_1 = input.nextDouble();
System.out.print("Enter the 2nd Operand : ");
double operand_2 = input.nextDouble();
double quotient = operand_1 / operand_2 ;
double remainder = operand_1 % operand_2;
System.out.println("The Quotient is " + quotient + " and Reminder is " + remainder + " of 2 number " + operand_1 + " and " + operand_2);
}
}
