import java.util.Scanner;
public class ConvertKilograms {
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the weight in Pounds : ");
double pounds = input.nextDouble();
double kilograms = pounds / 2.2 ; //1kg = 2.2 pounds
System.out.println("The Weight of the person in pounds is " + pounds + " and in kilograms is " + kilograms);
}
}