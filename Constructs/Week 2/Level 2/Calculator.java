import java.util.Scanner;
public class Calculator {
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter Number 1 : ");
float number1 = input.nextFloat();
System.out.print("Enter Number 2 : ");
float number2 = input.nextFloat();
input.close();
float add = number1 + number2;
float sub = number1 - number2;
float multiply = number1 * number2;
float divide = number1 / number2;
System.out.println("The addition, subtraction, multiplication and division value of 2 numbers " + number1 + " and " + number2 + " is " + add + "," + sub + "," + multiply + " and " + divide );
}
}
 
