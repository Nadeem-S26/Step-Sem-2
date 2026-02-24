import java.util.Scanner;
public class FahrenheitConvert{
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the celsius to fahrenheit: ");
double celsius = input.nextDouble();
input.close();
double fahrenheitResult = 32.0 + ( celsius * 9.0 / 5.0 );
System.out.println("The " + celsius + " Celsius  is " + fahrenheitResult + " Fahrenheit");
}
}