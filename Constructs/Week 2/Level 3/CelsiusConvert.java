import java.util.Scanner;
public class CelsiusConvert{
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the fahrenheit to celsius : ");
double fahrenheit = input.nextDouble();
input.close();
double celsiusResult = ( fahrenheit - 32.0 ) * 5.0 / 9.0;
System.out.println("The " + fahrenheit + " Fahrenheit is " + celsiusResult + " Celsuis");
}
}