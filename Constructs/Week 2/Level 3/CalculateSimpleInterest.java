import java.util.Scanner;
public class CalculateSimpleInterest{
public static void main (String[] args){
Scanner input = new Scanner (System.in);
System.out.print("Enter the Principal : ");
double principal = input.nextDouble();
System.out.print("Enter the Rate of Interest : ");
double rate = input.nextDouble();
System.out.print("Enter the time (in Year) : ");
double time = input.nextDouble();
double simple_interest = principal * rate * time / 100.0;
System.out.println("The Simple Interest is " + simple_interest + " for Principal " + principal +", Rate of Interest " + rate + " and Time " + time );
}
}